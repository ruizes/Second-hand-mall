package com.xianyu.service;

import java.util.List;

import com.xianyu.orm.ChatMessage;

public interface ChatMessageService {
	
	ChatMessage saveMessage(ChatMessage message);
	
	ChatMessage getById(Integer id);
	
	List<ChatMessage> getChatHistory(Integer senderId, Integer receiverId, Integer commodityId);
	
	List<ChatMessage> getChatHistory(Integer senderId, Integer receiverId, Integer commodityId, int page, int pageSize);
	
	List<ChatMessage> getUnreadMessages(Integer receiverId);
	
	List<ChatMessage> getUnreadMessages(Integer receiverId, Integer senderId);
	
	int countUnreadMessages(Integer receiverId);
	
	int countUnreadMessages(Integer receiverId, Integer senderId);
	
	void markAsRead(Integer messageId);
	
	void markAsRead(Integer senderId, Integer receiverId);
	
	List<Object[]> getRecentChats(Integer userId);
	
	void deleteMessage(Integer messageId);
	
	void deleteChat(Integer senderId, Integer receiverId, Integer commodityId);
	
	ChatMessage sendTextMessage(Integer senderId, Integer receiverId, Integer commodityId, String content);
	
	ChatMessage sendImageMessage(Integer senderId, Integer receiverId, Integer commodityId, String imageUrl);
}
