package com.xianyu.service;

import java.io.Serializable;
import java.util.Set;

public class ContentSafetyResult implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private boolean safe;
	
	private boolean containsSensitive;
	
	private Set<String> sensitiveWords;
	
	private String filteredContent;
	
	private String suggestion;
	
	private String riskLevel;
	
	public static final String RISK_LEVEL_HIGH = "HIGH";
	public static final String RISK_LEVEL_MEDIUM = "MEDIUM";
	public static final String RISK_LEVEL_LOW = "LOW";
	public static final String RISK_LEVEL_NORMAL = "NORMAL";
	
	public static final String SUGGESTION_BLOCK = "BLOCK";
	public static final String SUGGESTION_REVIEW = "REVIEW";
	public static final String SUGGESTION_PASS = "PASS";
	
	public ContentSafetyResult() {
		this.safe = true;
		this.containsSensitive = false;
		this.riskLevel = RISK_LEVEL_NORMAL;
		this.suggestion = SUGGESTION_PASS;
	}

	public boolean isSafe() {
		return safe;
	}

	public void setSafe(boolean safe) {
		this.safe = safe;
	}

	public boolean isContainsSensitive() {
		return containsSensitive;
	}

	public void setContainsSensitive(boolean containsSensitive) {
		this.containsSensitive = containsSensitive;
	}

	public Set<String> getSensitiveWords() {
		return sensitiveWords;
	}

	public void setSensitiveWords(Set<String> sensitiveWords) {
		this.sensitiveWords = sensitiveWords;
	}

	public String getFilteredContent() {
		return filteredContent;
	}

	public void setFilteredContent(String filteredContent) {
		this.filteredContent = filteredContent;
	}

	public String getSuggestion() {
		return suggestion;
	}

	public void setSuggestion(String suggestion) {
		this.suggestion = suggestion;
	}

	public String getRiskLevel() {
		return riskLevel;
	}

	public void setRiskLevel(String riskLevel) {
		this.riskLevel = riskLevel;
	}
	
	public boolean shouldBlock() {
		return SUGGESTION_BLOCK.equals(this.suggestion);
	}
	
	public boolean shouldReview() {
		return SUGGESTION_REVIEW.equals(this.suggestion);
	}
	
	public boolean shouldPass() {
		return SUGGESTION_PASS.equals(this.suggestion);
	}
	
	@Override
	public String toString() {
		return "ContentSafetyResult [safe=" + safe + ", containsSensitive=" + containsSensitive 
				+ ", sensitiveWords=" + sensitiveWords + ", riskLevel=" + riskLevel 
				+ ", suggestion=" + suggestion + "]";
	}
}
