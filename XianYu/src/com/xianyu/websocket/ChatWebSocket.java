package com.xianyu.websocket;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.websocket.OnClose;
import javax.websocket.OnError;
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;

import net.sf.json.JSONObject;

import org.apache.log4j.Logger;
import org.springframework.web.context.ContextLoader;
import org.springframework.web.context.WebApplicationContext;

import com.xianyu.orm.ChatMessage;
import com.xianyu.service.ChatMessageService;

@ServerEndpoint("/chat/{userId}")
public class ChatWebSocket {
	
	private static final Logger logger = Logger.getLogger(ChatWebSocket.class);
	
	private static ConcurrentHashMap<Integer, ChatWebSocket> webSocketSet = new ConcurrentHashMap<Integer, ChatWebSocket>();
	
	private Session session;
	
	private Integer userId;
	
	private ChatMessageService chatMessageService;
	
	@OnOpen
	public void onOpen(@PathParam("userId") String userIdStr, Session session) {
		this.session = session;
		this.userId = Integer.parseInt(userIdStr);
		
		webSocketSet.put(this.userId, this);
		
		logger.info("用户 " + userId + " 连接到聊天服务器，当前在线人数: " + webSocketSet.size());
		
		JSONObject connectMsg = new JSONObject();
		connectMsg.put("type", "connected");
		connectMsg.put("userId", this.userId);
		connectMsg.put("onlineCount", webSocketSet.size());
		
		try {
			sendMessage(connectMsg.toString());
		} catch (IOException e) {
			logger.error("发送连接确认消息失败", e);
		}
	}
	
	@OnClose
	public void onClose() {
		webSocketSet.remove(this.userId);
		logger.info("用户 " + userId + " 断开连接，当前在线人数: " + webSocketSet.size());
	}
	
	@OnMessage
	public void onMessage(String message, Session session) {
		logger.info("收到来自用户 " + userId + " 的消息: " + message);
		
		try {
			JSONObject jsonMsg = JSONObject.fromObject(message);
			String type = jsonMsg.optString("type", "text");
			
			if("ping".equals(type)) {
				JSONObject pongMsg = new JSONObject();
				pongMsg.put("type", "pong");
				sendMessage(pongMsg.toString());
				return;
			}
			
			if("text".equals(type) || "image".equals(type)) {
				handleChatMessage(jsonMsg);
			} else if("read".equals(type)) {
				handleReadMessage(jsonMsg);
			} else if("typing".equals(type)) {
				handleTypingMessage(jsonMsg);
			}
			
		} catch (Exception e) {
			logger.error("处理消息异常", e);
			
			JSONObject errorMsg = new JSONObject();
			errorMsg.put("type", "error");
			errorMsg.put("message", "消息格式错误");
			
			try {
				sendMessage(errorMsg.toString());
			} catch (IOException ex) {
				logger.error("发送错误消息失败", ex);
			}
		}
	}
	
	private void handleChatMessage(JSONObject jsonMsg) {
		Integer receiverId = jsonMsg.optInt("receiverId");
		Integer commodityId = jsonMsg.optInt("commodityId", 0);
		String content = jsonMsg.optString("content", "");
		String imageUrl = jsonMsg.optString("imageUrl", "");
		String type = jsonMsg.optString("type", "text");
		
		if(receiverId == null || receiverId <= 0) {
			logger.warn("消息接收者ID无效");
			return;
		}
		
		if(chatMessageService == null) {
			WebApplicationContext context = ContextLoader.getCurrentWebApplicationContext();
			chatMessageService = (ChatMessageService) context.getBean("chatMessageService");
		}
		
		ChatMessage savedMessage = null;
		
		if("image".equals(type) && imageUrl != null && !imageUrl.isEmpty()) {
			savedMessage = chatMessageService.sendImageMessage(
				this.userId, receiverId, 
				commodityId > 0 ? commodityId : null, 
				imageUrl
			);
		} else {
			if(content == null || content.trim().isEmpty()) {
				return;
			}
			savedMessage = chatMessageService.sendTextMessage(
				this.userId, receiverId, 
				commodityId > 0 ? commodityId : null, 
				content
			);
		}
		
		if(savedMessage != null) {
			JSONObject sendMsg = new JSONObject();
			sendMsg.put("type", "chat");
			sendMsg.put("messageId", savedMessage.getId());
			sendMsg.put("senderId", this.userId);
			sendMsg.put("receiverId", receiverId);
			sendMsg.put("commodityId", commodityId);
			sendMsg.put("content", savedMessage.getContent());
			sendMsg.put("imageUrl", savedMessage.getImageUrl());
			sendMsg.put("messageType", savedMessage.getMessageType());
			sendMsg.put("sendTime", savedMessage.getSendTime().getTime());
			sendMsg.put("safetyStatus", savedMessage.getSafetyStatus());
			sendMsg.put("riskLevel", savedMessage.getRiskLevel());
			sendMsg.put("suggestion", savedMessage.getSuggestion());
			
			if(savedMessage.isBlocked()) {
				JSONObject blockedMsg = new JSONObject();
				blockedMsg.put("type", "blocked");
				blockedMsg.put("message", "您发送的消息包含违规内容，已被拦截");
				blockedMsg.put("originalType", type);
				
				try {
					sendMessage(blockedMsg.toString());
				} catch (IOException e) {
					logger.error("发送拦截通知失败", e);
				}
			} else {
				try {
					sendMessage(sendMsg.toString());
				} catch (IOException e) {
					logger.error("发送消息到发送者失败", e);
				}
				
				ChatWebSocket receiverSocket = webSocketSet.get(receiverId);
				if(receiverSocket != null && receiverSocket.session.isOpen()) {
					try {
						receiverSocket.sendMessage(sendMsg.toString());
						logger.info("消息已发送给在线用户 " + receiverId);
					} catch (IOException e) {
						logger.error("发送消息给接收者失败", e);
					}
				} else {
					logger.info("接收者 " + receiverId + " 不在线，消息已保存到数据库");
				}
			}
		}
	}
	
	private void handleReadMessage(JSONObject jsonMsg) {
		Integer senderId = jsonMsg.optInt("senderId");
		
		if(senderId != null && senderId > 0 && chatMessageService != null) {
			chatMessageService.markAsRead(senderId, this.userId);
			
			JSONObject ackMsg = new JSONObject();
			ackMsg.put("type", "read_ack");
			ackMsg.put("senderId", senderId);
			ackMsg.put("receiverId", this.userId);
			
			ChatWebSocket senderSocket = webSocketSet.get(senderId);
			if(senderSocket != null && senderSocket.session.isOpen()) {
				try {
					senderSocket.sendMessage(ackMsg.toString());
				} catch (IOException e) {
					logger.error("发送已读确认失败", e);
				}
			}
		}
	}
	
	private void handleTypingMessage(JSONObject jsonMsg) {
		Integer receiverId = jsonMsg.optInt("receiverId");
		Integer commodityId = jsonMsg.optInt("commodityId", 0);
		boolean isTyping = jsonMsg.optBoolean("isTyping", true);
		
		if(receiverId != null && receiverId > 0) {
			JSONObject typingMsg = new JSONObject();
			typingMsg.put("type", "typing");
			typingMsg.put("senderId", this.userId);
			typingMsg.put("commodityId", commodityId);
			typingMsg.put("isTyping", isTyping);
			
			ChatWebSocket receiverSocket = webSocketSet.get(receiverId);
			if(receiverSocket != null && receiverSocket.session.isOpen()) {
				try {
					receiverSocket.sendMessage(typingMsg.toString());
				} catch (IOException e) {
					logger.error("发送正在输入状态失败", e);
				}
			}
		}
	}
	
	@OnError
	public void onError(Session session, Throwable error) {
		logger.error("WebSocket错误", error);
	}
	
	public void sendMessage(String message) throws IOException {
		this.session.getBasicRemote().sendText(message);
	}
	
	public static void sendMessageToUser(Integer userId, String message) {
		ChatWebSocket socket = webSocketSet.get(userId);
		if(socket != null && socket.session.isOpen()) {
			try {
				socket.sendMessage(message);
				logger.info("向用户 " + userId + " 发送消息: " + message);
			} catch (IOException e) {
				logger.error("向用户 " + userId + " 发送消息失败", e);
			}
		}
	}
	
	public static void broadcastMessage(String message) {
		for(Map.Entry<Integer, ChatWebSocket> entry : webSocketSet.entrySet()) {
			ChatWebSocket socket = entry.getValue();
			if(socket.session.isOpen()) {
				try {
					socket.sendMessage(message);
				} catch (IOException e) {
					logger.error("广播消息失败", e);
				}
			}
		}
	}
	
	public static boolean isUserOnline(Integer userId) {
		return webSocketSet.containsKey(userId);
	}
	
	public static int getOnlineCount() {
		return webSocketSet.size();
	}
	
	public Session getSession() {
		return session;
	}
	
	public Integer getUserId() {
		return userId;
	}
}
