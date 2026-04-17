package com.xianyu.orm;

import java.util.Date;

public class ChatMessage implements java.io.Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Integer id;
	
	private User sender;
	
	private User receiver;
	
	private Commodity commodity;
	
	private String content;
	
	private String imageUrl;
	
	private String messageType;
	
	private Date sendTime;
	
	private boolean read;
	
	private Date readTime;
	
	private boolean deleted;
	
	private String safetyStatus;
	
	private String riskLevel;
	
	private String suggestion;
	
	public static final String MESSAGE_TYPE_TEXT = "TEXT";
	public static final String MESSAGE_TYPE_IMAGE = "IMAGE";
	public static final String MESSAGE_TYPE_SYSTEM = "SYSTEM";
	
	public static final String SAFETY_STATUS_SAFE = "SAFE";
	public static final String SAFETY_STATUS_BLOCKED = "BLOCKED";
	public static final String SAFETY_STATUS_REVIEW = "REVIEW";
	public static final String SAFETY_STATUS_FILTERED = "FILTERED";
	
	public ChatMessage() {
		this.read = false;
		this.deleted = false;
		this.sendTime = new Date();
		this.messageType = MESSAGE_TYPE_TEXT;
		this.safetyStatus = SAFETY_STATUS_SAFE;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public User getSender() {
		return sender;
	}

	public void setSender(User sender) {
		this.sender = sender;
	}

	public User getReceiver() {
		return receiver;
	}

	public void setReceiver(User receiver) {
		this.receiver = receiver;
	}

	public Commodity getCommodity() {
		return commodity;
	}

	public void setCommodity(Commodity commodity) {
		this.commodity = commodity;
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

	public String getMessageType() {
		return messageType;
	}

	public void setMessageType(String messageType) {
		this.messageType = messageType;
	}

	public Date getSendTime() {
		return sendTime;
	}

	public void setSendTime(Date sendTime) {
		this.sendTime = sendTime;
	}

	public boolean isRead() {
		return read;
	}

	public void setRead(boolean read) {
		this.read = read;
	}

	public Date getReadTime() {
		return readTime;
	}

	public void setReadTime(Date readTime) {
		this.readTime = readTime;
	}

	public boolean isDeleted() {
		return deleted;
	}

	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}

	public String getSafetyStatus() {
		return safetyStatus;
	}

	public void setSafetyStatus(String safetyStatus) {
		this.safetyStatus = safetyStatus;
	}

	public String getRiskLevel() {
		return riskLevel;
	}

	public void setRiskLevel(String riskLevel) {
		this.riskLevel = riskLevel;
	}

	public String getSuggestion() {
		return suggestion;
	}

	public void setSuggestion(String suggestion) {
		this.suggestion = suggestion;
	}
	
	public boolean isTextMessage() {
		return MESSAGE_TYPE_TEXT.equals(this.messageType);
	}
	
	public boolean isImageMessage() {
		return MESSAGE_TYPE_IMAGE.equals(this.messageType);
	}
	
	public boolean isSystemMessage() {
		return MESSAGE_TYPE_SYSTEM.equals(this.messageType);
	}
	
	public boolean isBlocked() {
		return SAFETY_STATUS_BLOCKED.equals(this.safetyStatus);
	}
	
	public boolean isReviewed() {
		return SAFETY_STATUS_REVIEW.equals(this.safetyStatus);
	}
	
	public boolean isFiltered() {
		return SAFETY_STATUS_FILTERED.equals(this.safetyStatus);
	}
}
