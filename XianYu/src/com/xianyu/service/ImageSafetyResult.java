package com.xianyu.service;

import java.io.Serializable;
import java.util.List;

public class ImageSafetyResult implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private boolean safe;
	
	private String suggestion;
	
	private String riskLevel;
	
	private List<ImageLabel> labels;
	
	private String errorMessage;
	
	public static final String RISK_LEVEL_HIGH = "HIGH";
	public static final String RISK_LEVEL_MEDIUM = "MEDIUM";
	public static final String RISK_LEVEL_LOW = "LOW";
	public static final String RISK_LEVEL_NORMAL = "NORMAL";
	
	public static final String SUGGESTION_BLOCK = "BLOCK";
	public static final String SUGGESTION_REVIEW = "REVIEW";
	public static final String SUGGESTION_PASS = "PASS";
	
	public static class ImageLabel {
		private String label;
		private String category;
		private float confidence;
		private String subLabel;
		
		public ImageLabel() {}
		
		public ImageLabel(String label, String category, float confidence) {
			this.label = label;
			this.category = category;
			this.confidence = confidence;
		}

		public String getLabel() {
			return label;
		}

		public void setLabel(String label) {
			this.label = label;
		}

		public String getCategory() {
			return category;
		}

		public void setCategory(String category) {
			this.category = category;
		}

		public float getConfidence() {
			return confidence;
		}

		public void setConfidence(float confidence) {
			this.confidence = confidence;
		}

		public String getSubLabel() {
			return subLabel;
		}

		public void setSubLabel(String subLabel) {
			this.subLabel = subLabel;
		}
		
		@Override
		public String toString() {
			return "ImageLabel [label=" + label + ", category=" + category 
					+ ", confidence=" + confidence + ", subLabel=" + subLabel + "]";
		}
	}
	
	public ImageSafetyResult() {
		this.safe = true;
		this.riskLevel = RISK_LEVEL_NORMAL;
		this.suggestion = SUGGESTION_PASS;
	}

	public boolean isSafe() {
		return safe;
	}

	public void setSafe(boolean safe) {
		this.safe = safe;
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

	public List<ImageLabel> getLabels() {
		return labels;
	}

	public void setLabels(List<ImageLabel> labels) {
		this.labels = labels;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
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
		return "ImageSafetyResult [safe=" + safe + ", suggestion=" + suggestion 
				+ ", riskLevel=" + riskLevel + ", labels=" + labels 
				+ ", errorMessage=" + errorMessage + "]";
	}
}
