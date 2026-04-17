<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
	String path = request.getContextPath();
	String basePath = request.getScheme() + "://"
			+ request.getServerName() + ":" + request.getServerPort()
			+ path + "/";
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="utf-8" />
<title>在线聊天</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/pintuer.css" />
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/web.css" />
<link rel="stylesheet" type="text/css"
	href="${pageContext.request.contextPath}/js/font-awesome-4.5.0/css/font-awesome.min.css" />
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/jquery.js"></script>
<script type="text/javascript"
	src="${pageContext.request.contextPath}/js/pintuer.js"></script>
<style>
.chat-container {
	display: flex;
	height: 600px;
	border: 1px solid #ddd;
	border-radius: 5px;
	overflow: hidden;
}

.chat-list {
	width: 300px;
	border-right: 1px solid #ddd;
	background: #f8f8f8;
	overflow-y: auto;
}

.chat-list-item {
	padding: 15px;
	border-bottom: 1px solid #eee;
	cursor: pointer;
	display: flex;
	align-items: center;
}

.chat-list-item:hover {
	background: #f0f0f0;
}

.chat-list-item.active {
	background: #e8f4fc;
	border-left: 3px solid #0e90d2;
}

.chat-avatar {
	width: 50px;
	height: 50px;
	border-radius: 50%;
	background: #ddd;
	display: flex;
	align-items: center;
	justify-content: center;
	margin-right: 12px;
	overflow: hidden;
}

.chat-avatar img {
	width: 100%;
	height: 100%;
	object-fit: cover;
}

.chat-info {
	flex: 1;
}

.chat-name {
	font-weight: bold;
	margin-bottom: 5px;
}

.chat-preview {
	color: #999;
	font-size: 12px;
	overflow: hidden;
	text-overflow: ellipsis;
	white-space: nowrap;
}

.chat-time {
	color: #bbb;
	font-size: 12px;
}

.chat-unread {
	background: #ff6b6b;
	color: white;
	border-radius: 10px;
	padding: 2px 6px;
	font-size: 12px;
	margin-left: 10px;
}

.chat-main {
	flex: 1;
	display: flex;
	flex-direction: column;
}

.chat-header {
	padding: 15px;
	border-bottom: 1px solid #ddd;
	background: #f8f8f8;
	font-weight: bold;
}

.chat-messages {
	flex: 1;
	overflow-y: auto;
	padding: 15px;
	background: #fafafa;
}

.message-item {
	margin-bottom: 15px;
	display: flex;
}

.message-item.self {
	justify-content: flex-end;
}

.message-avatar {
	width: 40px;
	height: 40px;
	border-radius: 50%;
	background: #ddd;
	display: flex;
	align-items: center;
	justify-content: center;
	flex-shrink: 0;
	overflow: hidden;
}

.message-avatar img {
	width: 100%;
	height: 100%;
	object-fit: cover;
}

.message-content {
	max-width: 60%;
	margin: 0 10px;
}

.message-bubble {
	padding: 10px 15px;
	border-radius: 10px;
	background: white;
	box-shadow: 0 1px 2px rgba(0,0,0,0.1);
	word-break: break-word;
}

.message-item.self .message-bubble {
	background: #0e90d2;
	color: white;
}

.message-time {
	font-size: 12px;
	color: #999;
	margin-top: 5px;
}

.message-item.self .message-time {
	text-align: right;
}

.message-image {
	max-width: 200px;
	border-radius: 5px;
	cursor: pointer;
}

.message-system {
	text-align: center;
	color: #999;
	font-size: 12px;
	margin: 10px 0;
}

.message-blocked {
	background: #ffe6e6 !important;
	color: #d9534f !important;
	border: 1px dashed #d9534f;
}

.message-filtered {
	background: #fff9e6 !important;
	color: #f0ad4e !important;
	border: 1px dashed #f0ad4e;
}

.chat-input-container {
	padding: 15px;
	border-top: 1px solid #ddd;
	background: white;
}

.chat-input-toolbar {
	margin-bottom: 10px;
}

.chat-input-toolbar button {
	background: none;
	border: none;
	color: #666;
	cursor: pointer;
	margin-right: 15px;
	font-size: 18px;
}

.chat-input-toolbar button:hover {
	color: #0e90d2;
}

.chat-input {
	display: flex;
	gap: 10px;
}

.chat-input textarea {
	flex: 1;
	height: 60px;
	resize: none;
	padding: 10px;
	border: 1px solid #ddd;
	border-radius: 5px;
	font-size: 14px;
}

.chat-input button {
	width: 80px;
	height: 60px;
	background: #0e90d2;
	color: white;
	border: none;
	border-radius: 5px;
	cursor: pointer;
	font-size: 14px;
}

.chat-input button:hover {
	background: #0c79b1;
}

.empty-chat {
	display: flex;
	align-items: center;
	justify-content: center;
	height: 100%;
	color: #999;
	font-size: 16px;
}

.typing-indicator {
	color: #999;
	font-size: 12px;
	font-style: italic;
	padding: 5px 15px;
}

.commodity-info {
	display: flex;
	align-items: center;
	padding: 10px;
	background: #f8f8f8;
	border-bottom: 1px solid #ddd;
}

.commodity-info img {
	width: 60px;
	height: 60px;
	object-fit: cover;
	border-radius: 5px;
	margin-right: 10px;
}

.commodity-info-text {
	flex: 1;
}

.commodity-info-text h4 {
	margin: 0 0 5px 0;
	font-size: 14px;
}

.commodity-info-text p {
	margin: 0;
	color: #ff6b6b;
	font-weight: bold;
}

.hidden {
	display: none !important;
}
</style>
</head>
<body>
	<%@include file="../common/top.jspf"%>
	
	<div class="container" style="margin-top: 20px;">
		<div class="line">
			<div class="x12">
				<h2><i class="fa fa-comments"></i> 在线聊天</h2>
				<hr/>
			</div>
		</div>
		
		<div class="line">
			<div class="x12">
				<div class="chat-container">
					<div class="chat-list" id="chatList">
						<!-- 聊天列表将通过JS动态加载 -->
					</div>
					
					<div class="chat-main">
						<div class="chat-header" id="chatHeader">
							选择一个聊天开始对话
						</div>
						
						<div class="commodity-info hidden" id="commodityInfo">
							<!-- 商品信息 -->
						</div>
						
						<div class="chat-messages" id="chatMessages">
							<div class="empty-chat">
								选择左侧聊天列表开始对话
							</div>
						</div>
						
						<div class="typing-indicator hidden" id="typingIndicator">
							对方正在输入...
						</div>
						
						<div class="chat-input-container" id="chatInputContainer">
							<div class="chat-input-toolbar">
								<button type="button" title="发送图片" id="btnImage">
									<i class="fa fa-image"></i>
								</button>
								<button type="button" title="表情" id="btnEmoji">
									<i class="fa fa-smile-o"></i>
								</button>
							</div>
							<div class="chat-input">
								<textarea id="messageInput" placeholder="输入消息..."></textarea>
								<button type="button" id="btnSend">发送</button>
							</div>
							<input type="file" id="imageUpload" accept="image/*" style="display: none;">
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>

<script type="text/javascript">
var currentUserId = ${currentUserId};
var currentChatUserId = null;
var currentCommodityId = ${commodity != null ? commodity.id : 'null'};
var websocket = null;
var typingTimer = null;
var isTyping = false;

$(function() {
	initWebSocket();
	loadChatList();
	
	if(${receiverId != null && receiverId > 0}) {
		currentChatUserId = ${receiverId};
		loadChatHistory();
	}
	
	$('#btnSend').click(sendMessage);
	$('#messageInput').keydown(function(e) {
		if(e.keyCode == 13 && !e.shiftKey) {
			e.preventDefault();
			sendMessage();
		}
	});
	
	$('#messageInput').on('input', function() {
		handleTyping();
	});
	
	$('#btnImage').click(function() {
		$('#imageUpload').click();
	});
	
	$('#imageUpload').change(function() {
		if(this.files && this.files[0]) {
			uploadImage(this.files[0]);
		}
	});
});

function initWebSocket() {
	var wsProtocol = window.location.protocol === 'https:' ? 'wss:' : 'ws:';
	var wsUrl = wsProtocol + '//' + window.location.host + '${pageContext.request.contextPath}/chat/' + currentUserId;
	
	console.log('连接WebSocket: ' + wsUrl);
	
	try {
		websocket = new WebSocket(wsUrl);
		
		websocket.onopen = function(event) {
			console.log('WebSocket连接成功');
		};
		
		websocket.onmessage = function(event) {
			console.log('收到消息: ' + event.data);
			handleWebSocketMessage(JSON.parse(event.data));
		};
		
		websocket.onerror = function(event) {
			console.error('WebSocket错误');
		};
		
		websocket.onclose = function(event) {
			console.log('WebSocket连接关闭');
			setTimeout(initWebSocket, 5000);
		};
	} catch(e) {
		console.error('创建WebSocket失败: ' + e);
	}
}

function handleWebSocketMessage(msg) {
	if(msg.type === 'chat') {
		if(msg.senderId === currentChatUserId || msg.senderId === currentUserId) {
			addMessageToUI(msg);
			
			if(msg.senderId !== currentUserId) {
				markAsRead(msg.senderId);
			}
		}
		
		if(msg.senderId !== currentUserId) {
			loadChatList();
		}
	} else if(msg.type === 'typing') {
		if(msg.senderId === currentChatUserId) {
			showTypingIndicator(msg.isTyping);
		}
	} else if(msg.type === 'read_ack') {
		console.log('消息已读确认');
	} else if(msg.type === 'blocked') {
		alert('您发送的消息包含违规内容，已被拦截。请遵守平台规则，文明交流。');
	} else if(msg.type === 'connected') {
		console.log('连接确认，在线人数: ' + msg.onlineCount);
	}
}

function loadChatList() {
	$.ajax({
		url: '${pageContext.request.contextPath}/Member/chat_chatList.action',
		type: 'POST',
		dataType: 'json',
		success: function(res) {
			if(res.success) {
				renderChatList(res.data);
			}
		},
		error: function() {
			console.error('加载聊天列表失败');
		}
	});
}

function renderChatList(chats) {
	var html = '';
	
	if(!chats || chats.length === 0) {
		html = '<div style="padding: 20px; text-align: center; color: #999;">暂无聊天记录</div>';
	} else {
		for(var i = 0; i < chats.length; i++) {
			var chat = chats[i];
			var otherUserId = chat.otherUserId;
			var otherUserName = chat.senderId === currentUserId ? chat.receiverName : chat.senderName;
			var unreadCount = chat.unreadCount || 0;
			var isActive = otherUserId === currentChatUserId;
			
			html += '<div class="chat-list-item' + (isActive ? ' active' : '') + '" ' +
					'data-user-id="' + otherUserId + '" ' +
					'data-commodity-id="' + (chat.commodityId || '') + '">';
			html += '<div class="chat-avatar">';
			html += '<i class="fa fa-user"></i>';
			html += '</div>';
			html += '<div class="chat-info">';
			html += '<div class="chat-name">';
			html += otherUserName;
			html += chat.isOnline ? ' <span style="color: #5cb85c; font-size: 12px;">[在线]</span>' : '';
			html += '</div>';
			html += '<div class="chat-preview">';
			html += chat.messageType === 'IMAGE' ? '[图片]' : (chat.content || '');
			html += '</div>';
			html += '</div>';
			html += '<div style="text-align: right;">';
			if(unreadCount > 0) {
				html += '<span class="chat-unread">' + unreadCount + '</span>';
			}
			html += '<div class="chat-time">' + formatTime(chat.sendTime) + '</div>';
			html += '</div>';
			html += '</div>';
		}
	}
	
	$('#chatList').html(html);
	
	$('.chat-list-item').click(function() {
		$('.chat-list-item').removeClass('active');
		$(this).addClass('active');
		
		currentChatUserId = parseInt($(this).data('user-id'));
		var commodityId = $(this).data('commodity-id');
		currentCommodityId = commodityId ? parseInt(commodityId) : null;
		
		loadChatHistory();
	});
}

function loadChatHistory() {
	if(!currentChatUserId) return;
	
	$.ajax({
		url: '${pageContext.request.contextPath}/Member/chat_history.action',
		type: 'POST',
		data: {
			receiverId: currentChatUserId,
			commodityId: currentCommodityId || ''
		},
		dataType: 'json',
		success: function(res) {
			if(res.success) {
				renderChatMessages(res.data);
				markAsRead(currentChatUserId);
			}
		},
		error: function() {
			console.error('加载聊天记录失败');
		}
	});
}

function renderChatMessages(messages) {
	var chatHeader = $('#chatHeader');
	var chatMessages = $('#chatMessages');
	var commodityInfo = $('#commodityInfo');
	
	if(currentCommodityId && messages.length > 0) {
		var firstMsg = messages[0];
		if(firstMsg.commodityName) {
			chatHeader.html('与 ' + (firstMsg.senderId === currentUserId ? firstMsg.receiverName : firstMsg.senderName) + ' 的聊天');
			
			commodityInfo.removeClass('hidden');
			commodityInfo.html(
				'<img src="${pageContext.request.contextPath}/uploadImg/' + (firstMsg.commodityImg || '') + '" onerror="this.src=\'${pageContext.request.contextPath}/img/head-img.png\'">' +
				'<div class="commodity-info-text">' +
				'<h4>' + firstMsg.commodityName + '</h4>' +
				'<p>点击查看商品详情</p>' +
				'</div>'
			);
		}
	} else {
		commodityInfo.addClass('hidden');
		if(messages.length > 0) {
			var firstMsg = messages[0];
			chatHeader.html('与 ' + (firstMsg.senderId === currentUserId ? firstMsg.receiverName : firstMsg.senderName) + ' 的聊天');
		}
	}
	
	if(!messages || messages.length === 0) {
		chatMessages.html('<div class="empty-chat">暂无聊天记录，开始对话吧</div>');
		return;
	}
	
	var html = '';
	for(var i = 0; i < messages.length; i++) {
		var msg = messages[i];
		var isSelf = msg.senderId === currentUserId;
		var msgClass = isSelf ? 'self' : '';
		
		var extraClass = '';
		var safetyNote = '';
		if(msg.safetyStatus === 'BLOCKED') {
			extraClass = ' message-blocked';
			safetyNote = '<div style="font-size: 11px; margin-top: 5px; opacity: 0.8;">[消息已被拦截]</div>';
		} else if(msg.safetyStatus === 'FILTERED') {
			extraClass = ' message-filtered';
			safetyNote = '<div style="font-size: 11px; margin-top: 5px; opacity: 0.8;">[部分内容已过滤]</div>';
		}
		
		html += '<div class="message-item ' + msgClass + '">';
		if(!isSelf) {
			html += '<div class="message-avatar"><i class="fa fa-user"></i></div>';
		}
		html += '<div class="message-content">';
		
		if(msg.messageType === 'SYSTEM') {
			html += '<div class="message-system">' + msg.content + '</div>';
		} else if(msg.messageType === 'IMAGE') {
			html += '<div class="message-bubble' + extraClass + '">';
			html += '<img class="message-image" src="${pageContext.request.contextPath}/uploadImg/' + (msg.imageUrl || '') + '" onclick="viewImage(this)">';
			html += safetyNote;
			html += '</div>';
		} else {
			html += '<div class="message-bubble' + extraClass + '">';
			html += escapeHtml(msg.content || '');
			html += safetyNote;
			html += '</div>';
		}
		
		html += '<div class="message-time">' + formatTime(msg.sendTime) + '</div>';
		html += '</div>';
		if(isSelf) {
			html += '<div class="message-avatar"><i class="fa fa-user"></i></div>';
		}
		html += '</div>';
	}
	
	chatMessages.html(html);
	scrollToBottom();
}

function addMessageToUI(msg) {
	var isSelf = msg.senderId === currentUserId;
	var msgClass = isSelf ? 'self' : '';
	
	var extraClass = '';
	var safetyNote = '';
	if(msg.safetyStatus === 'BLOCKED') {
		extraClass = ' message-blocked';
		safetyNote = '<div style="font-size: 11px; margin-top: 5px; opacity: 0.8;">[消息已被拦截]</div>';
	} else if(msg.safetyStatus === 'FILTERED') {
		extraClass = ' message-filtered';
		safetyNote = '<div style="font-size: 11px; margin-top: 5px; opacity: 0.8;">[部分内容已过滤]</div>';
	}
	
	var html = '<div class="message-item ' + msgClass + '">';
	if(!isSelf) {
		html += '<div class="message-avatar"><i class="fa fa-user"></i></div>';
	}
	html += '<div class="message-content">';
	
	if(msg.messageType === 'IMAGE') {
		html += '<div class="message-bubble' + extraClass + '">';
		html += '<img class="message-image" src="${pageContext.request.contextPath}/uploadImg/' + (msg.imageUrl || '') + '" onclick="viewImage(this)">';
		html += safetyNote;
		html += '</div>';
	} else {
		html += '<div class="message-bubble' + extraClass + '">';
		html += escapeHtml(msg.content || '');
		html += safetyNote;
		html += '</div>';
	}
	
	html += '<div class="message-time">' + formatTime(msg.sendTime) + '</div>';
	html += '</div>';
	if(isSelf) {
		html += '<div class="message-avatar"><i class="fa fa-user"></i></div>';
	}
	html += '</div>';
	
	$('.empty-chat').remove();
	$('#chatMessages').append(html);
	scrollToBottom();
}

function sendMessage() {
	var input = $('#messageInput');
	var content = input.val().trim();
	
	if(!content) return;
	if(!currentChatUserId) {
		alert('请先选择聊天对象');
		return;
	}
	
	if(websocket && websocket.readyState === WebSocket.OPEN) {
		var msg = {
			type: 'text',
			receiverId: currentChatUserId,
			commodityId: currentCommodityId,
			content: content
		};
		
		websocket.send(JSON.stringify(msg));
		input.val('');
	} else {
		$.ajax({
			url: '${pageContext.request.contextPath}/Member/chat_send.action',
			type: 'POST',
			data: {
				receiverId: currentChatUserId,
				commodityId: currentCommodityId || '',
				content: content
			},
			dataType: 'json',
			success: function(res) {
				if(res.success) {
					if(res.blocked) {
						alert(res.message || '消息包含违规内容，已被拦截');
					} else {
						addMessageToUI(res.data);
					}
					$('#messageInput').val('');
					loadChatList();
				} else {
					alert(res.message || '发送失败');
				}
			},
			error: function() {
				alert('发送失败，请稍后重试');
			}
		});
	}
}

function uploadImage(file) {
	if(!currentChatUserId) {
		alert('请先选择聊天对象');
		return;
	}
	
	var formData = new FormData();
	formData.append('image', file);
	
	$.ajax({
		url: '${pageContext.request.contextPath}/uploadImg',
		type: 'POST',
		data: formData,
		processData: false,
		contentType: false,
		success: function(res) {
			if(res.success) {
				if(websocket && websocket.readyState === WebSocket.OPEN) {
					var msg = {
						type: 'image',
						receiverId: currentChatUserId,
						commodityId: currentCommodityId,
						imageUrl: res.fileName
					};
					websocket.send(JSON.stringify(msg));
				} else {
					$.ajax({
						url: '${pageContext.request.contextPath}/Member/chat_send.action',
						type: 'POST',
						data: {
							receiverId: currentChatUserId,
							commodityId: currentCommodityId || '',
							imageUrl: res.fileName
						},
						dataType: 'json',
						success: function(res) {
							if(res.success) {
								if(res.blocked) {
									alert('图片包含违规内容，已被拦截');
								} else {
									addMessageToUI(res.data);
								}
								loadChatList();
							}
						}
					});
				}
			} else {
				alert('上传失败');
			}
		},
		error: function() {
			alert('上传失败');
		}
	});
}

function handleTyping() {
	if(!websocket || websocket.readyState !== WebSocket.OPEN) return;
	
	if(typingTimer) {
		clearTimeout(typingTimer);
	}
	
	if(!isTyping) {
		isTyping = true;
		var msg = {
			type: 'typing',
			receiverId: currentChatUserId,
			commodityId: currentCommodityId,
			isTyping: true
		};
		websocket.send(JSON.stringify(msg));
	}
	
	typingTimer = setTimeout(function() {
		isTyping = false;
		var msg = {
			type: 'typing',
			receiverId: currentChatUserId,
			commodityId: currentCommodityId,
			isTyping: false
		};
		websocket.send(JSON.stringify(msg));
	}, 2000);
}

function showTypingIndicator(show) {
	var indicator = $('#typingIndicator');
	if(show) {
		indicator.removeClass('hidden');
		setTimeout(function() {
			indicator.addClass('hidden');
		}, 3000);
	} else {
		indicator.addClass('hidden');
	}
}

function markAsRead(senderId) {
	$.ajax({
		url: '${pageContext.request.contextPath}/Member/chat_markAsRead.action',
		type: 'POST',
		data: {
			receiverId: senderId
		},
		success: function() {
			loadChatList();
		}
	});
}

function scrollToBottom() {
	var chatMessages = $('#chatMessages');
	chatMessages.scrollTop(chatMessages[0].scrollHeight);
}

function formatTime(timestamp) {
	if(!timestamp) return '';
	
	var date = new Date(timestamp);
	var now = new Date();
	var today = new Date(now.getFullYear(), now.getMonth(), now.getDate());
	var msgDate = new Date(date.getFullYear(), date.getMonth(), date.getDate());
	
	var hours = date.getHours().toString().padStart(2, '0');
	var minutes = date.getMinutes().toString().padStart(2, '0');
	
	if(msgDate.getTime() === today.getTime()) {
		return hours + ':' + minutes;
	} else if(today.getTime() - msgDate.getTime() < 24 * 60 * 60 * 1000) {
		return '昨天 ' + hours + ':' + minutes;
	} else {
		return (date.getMonth() + 1) + '-' + date.getDate() + ' ' + hours + ':' + minutes;
	}
}

function escapeHtml(text) {
	var div = document.createElement('div');
	div.textContent = text;
	return div.innerHTML;
}

function viewImage(img) {
	window.open(img.src);
}
</script>
</body>
</html>
