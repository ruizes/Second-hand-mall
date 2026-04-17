package com.xianyu.action;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;
import net.sf.json.processors.JsonValueProcessor;

import org.apache.struts2.ServletActionContext;

import com.opensymphony.xwork2.ActionContext;
import com.xianyu.orm.ChatMessage;
import com.xianyu.orm.Commodity;
import com.xianyu.orm.User;
import com.xianyu.service.ChatMessageService;
import com.xianyu.service.CommodityService;
import com.xianyu.service.ContentSafetyResult;
import com.xianyu.service.ContentSafetyService;
import com.xianyu.websocket.ChatWebSocket;

public class ChatAction extends BaseAction<ChatMessage> {
	
	private static final long serialVersionUID = 1L;
	
	@Resource
	private ChatMessageService chatMessageService;
	
	@Resource
	private ContentSafetyService contentSafetyService;
	
	@Resource
	private CommodityService commodityService;
	
	private Integer receiverId;
	private Integer commodityId;
	private String content;
	private String imageUrl;
	private int page = 1;
	private int pageSize = 20;
	
	public String chatPage() {
		User currentUser = (User) ActionContext.getContext().getSession().get("loginer");
		if(currentUser == null) {
			return "login";
		}
		
		if(receiverId != null) {
			ActionContext.getContext().put("receiverId", receiverId);
		}
		
		if(commodityId != null) {
			Commodity commodity = commodityService.getById(commodityId);
			ActionContext.getContext().put("commodity", commodity);
		}
		
		ActionContext.getContext().put("currentUserId", currentUser.getId());
		
		return "chatPage";
	}
	
	public String chatList() {
		User currentUser = (User) ActionContext.getContext().getSession().get("loginer");
		if(currentUser == null) {
			returnJsonError("请先登录");
			return null;
		}
		
		List<Object[]> recentChats = chatMessageService.getRecentChats(currentUser.getId());
		
		JSONArray jsonArray = new JSONArray();
		
		for(Object[] row : recentChats) {
			JSONObject chatObj = new JSONObject();
			
			int otherUserId = 0;
			int senderId = row[1] != null ? ((Number) row[1]).intValue() : 0;
			
			if(senderId == currentUser.getId()) {
				otherUserId = row[2] != null ? ((Number) row[2]).intValue() : 0;
			} else {
				otherUserId = senderId;
			}
			
			chatObj.put("id", row[0]);
			chatObj.put("senderId", row[1]);
			chatObj.put("receiverId", row[2]);
			chatObj.put("otherUserId", otherUserId);
			chatObj.put("commodityId", row[3]);
			chatObj.put("content", row[4]);
			chatObj.put("imageUrl", row[5]);
			chatObj.put("messageType", row[6]);
			chatObj.put("sendTime", row[7]);
			chatObj.put("isRead", row[8]);
			chatObj.put("senderName", row[9]);
			chatObj.put("receiverName", row[10]);
			chatObj.put("commodityName", row[11]);
			chatObj.put("commodityImg", row[12]);
			chatObj.put("unreadCount", row[13]);
			
			chatObj.put("isOnline", ChatWebSocket.isUserOnline(otherUserId));
			
			jsonArray.add(chatObj);
		}
		
		JSONObject result = new JSONObject();
		result.put("success", true);
		result.put("data", jsonArray);
		result.put("onlineCount", ChatWebSocket.getOnlineCount());
		
		returnJson(result);
		return null;
	}
	
	public String history() {
		User currentUser = (User) ActionContext.getContext().getSession().get("loginer");
		if(currentUser == null) {
			returnJsonError("请先登录");
			return null;
		}
		
		if(receiverId == null) {
			returnJsonError("接收者ID不能为空");
			return null;
		}
		
		List<ChatMessage> messages = chatMessageService.getChatHistory(
			currentUser.getId(), receiverId, 
			commodityId, page, pageSize
		);
		
		chatMessageService.markAsRead(receiverId, currentUser.getId());
		
		JSONArray jsonArray = new JSONArray();
		JsonConfig jsonConfig = createJsonConfig();
		
		for(ChatMessage msg : messages) {
			JSONObject msgObj = JSONObject.fromObject(msg, jsonConfig);
			
			if(msg.getSender() != null) {
				msgObj.put("senderName", msg.getSender().getUsername());
			}
			if(msg.getReceiver() != null) {
				msgObj.put("receiverName", msg.getReceiver().getUsername());
			}
			if(msg.getCommodity() != null) {
				msgObj.put("commodityName", msg.getCommodity().getName());
				msgObj.put("commodityImg", msg.getCommodity().getImgUrl());
			}
			
			jsonArray.add(msgObj);
		}
		
		JSONObject result = new JSONObject();
		result.put("success", true);
		result.put("data", jsonArray);
		result.put("page", page);
		result.put("pageSize", pageSize);
		
		returnJson(result);
		return null;
	}
	
	public String send() {
		User currentUser = (User) ActionContext.getContext().getSession().get("loginer");
		if(currentUser == null) {
			returnJsonError("请先登录");
			return null;
		}
		
		if(receiverId == null) {
			returnJsonError("接收者ID不能为空");
			return null;
		}
		
		ChatMessage savedMessage = null;
		
		if(imageUrl != null && !imageUrl.isEmpty()) {
			savedMessage = chatMessageService.sendImageMessage(
				currentUser.getId(), receiverId,
				commodityId, imageUrl
			);
		} else {
			if(content == null || content.trim().isEmpty()) {
				returnJsonError("消息内容不能为空");
				return null;
			}
			
			savedMessage = chatMessageService.sendTextMessage(
				currentUser.getId(), receiverId,
				commodityId, content
			);
		}
		
		if(savedMessage == null) {
			returnJsonError("发送消息失败");
			return null;
		}
		
		JSONObject result = new JSONObject();
		result.put("success", true);
		
		JSONObject msgObj = new JSONObject();
		msgObj.put("id", savedMessage.getId());
		msgObj.put("senderId", savedMessage.getSender().getId());
		msgObj.put("receiverId", savedMessage.getReceiver().getId());
		msgObj.put("content", savedMessage.getContent());
		msgObj.put("imageUrl", savedMessage.getImageUrl());
		msgObj.put("messageType", savedMessage.getMessageType());
		msgObj.put("sendTime", savedMessage.getSendTime().getTime());
		msgObj.put("safetyStatus", savedMessage.getSafetyStatus());
		msgObj.put("riskLevel", savedMessage.getRiskLevel());
		msgObj.put("suggestion", savedMessage.getSuggestion());
		
		if(savedMessage.isBlocked()) {
			result.put("blocked", true);
			result.put("message", "您发送的消息包含违规内容，已被拦截");
		} else if(savedMessage.isFiltered()) {
			result.put("filtered", true);
			result.put("originalContent", content);
		}
		
		result.put("data", msgObj);
		
		returnJson(result);
		return null;
	}
	
	public String markAsRead() {
		User currentUser = (User) ActionContext.getContext().getSession().get("loginer");
		if(currentUser == null) {
			returnJsonError("请先登录");
			return null;
		}
		
		if(model.getId() != null) {
			chatMessageService.markAsRead(model.getId());
		} else if(receiverId != null) {
			chatMessageService.markAsRead(receiverId, currentUser.getId());
		}
		
		JSONObject result = new JSONObject();
		result.put("success", true);
		
		returnJson(result);
		return null;
	}
	
	public String unreadCount() {
		User currentUser = (User) ActionContext.getContext().getSession().get("loginer");
		if(currentUser == null) {
			returnJsonError("请先登录");
			return null;
		}
		
		int count;
		if(receiverId != null) {
			count = chatMessageService.countUnreadMessages(currentUser.getId(), receiverId);
		} else {
			count = chatMessageService.countUnreadMessages(currentUser.getId());
		}
		
		JSONObject result = new JSONObject();
		result.put("success", true);
		result.put("count", count);
		
		returnJson(result);
		return null;
	}
	
	public String checkContent() {
		User currentUser = (User) ActionContext.getContext().getSession().get("loginer");
		if(currentUser == null) {
			returnJsonError("请先登录");
			return null;
		}
		
		if(content == null || content.trim().isEmpty()) {
			JSONObject result = new JSONObject();
			result.put("success", true);
			result.put("safe", true);
			result.put("containsSensitive", false);
			returnJson(result);
			return null;
		}
		
		ContentSafetyResult safetyResult = contentSafetyService.checkContent(content);
		
		JSONObject result = new JSONObject();
		result.put("success", true);
		result.put("safe", safetyResult.isSafe());
		result.put("containsSensitive", safetyResult.isContainsSensitive());
		result.put("riskLevel", safetyResult.getRiskLevel());
		result.put("suggestion", safetyResult.getSuggestion());
		result.put("filteredContent", safetyResult.getFilteredContent());
		
		if(safetyResult.getSensitiveWords() != null && !safetyResult.getSensitiveWords().isEmpty()) {
			JSONArray sensitiveArr = new JSONArray();
			for(String word : safetyResult.getSensitiveWords()) {
				sensitiveArr.add(word);
			}
			result.put("sensitiveWords", sensitiveArr);
		}
		
		returnJson(result);
		return null;
	}
	
	private void returnJson(JSONObject json) {
		HttpServletResponse response = ServletActionContext.getResponse();
		response.setContentType("application/json;charset=UTF-8");
		response.setHeader("Cache-Control", "no-cache");
		
		try {
			response.getWriter().write(json.toString());
			response.getWriter().flush();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private void returnJsonError(String message) {
		JSONObject result = new JSONObject();
		result.put("success", false);
		result.put("message", message);
		returnJson(result);
	}
	
	private JsonConfig createJsonConfig() {
		JsonConfig jsonConfig = new JsonConfig();
		
		jsonConfig.registerJsonValueProcessor(Date.class, new JsonValueProcessor() {
			@Override
			public Object processObjectValue(String key, Object value, JsonConfig jsonConfig) {
				if(value == null) {
					return null;
				}
				return ((Date) value).getTime();
			}
			
			@Override
			public Object processArrayValue(Object value, JsonConfig jsonConfig) {
				return null;
			}
		});
		
		jsonConfig.setExcludes(new String[]{
			"hibernateLazyInitializer", "handler", "user", "lanMu", "messages",
			"commodities", "sender", "receiver", "commodity", "orders", "addresses"
		});
		
		return jsonConfig;
	}

	public Integer getReceiverId() {
		return receiverId;
	}

	public void setReceiverId(Integer receiverId) {
		this.receiverId = receiverId;
	}

	public Integer getCommodityId() {
		return commodityId;
	}

	public void setCommodityId(Integer commodityId) {
		this.commodityId = commodityId;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

	public int getPageSize() {
		return pageSize;
	}

	public void setPageSize(int pageSize) {
		this.pageSize = pageSize;
	}
}
