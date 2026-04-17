package com.xianyu.service.impl;

import java.util.Set;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Service;

import com.xianyu.service.ContentSafetyResult;
import com.xianyu.service.ContentSafetyService;
import com.xianyu.service.ImageSafetyResult;
import com.xianyu.util.SensitiveWordFilter;

@Service("contentSafetyService")
public class ContentSafetyServiceImpl implements ContentSafetyService {
	
	private static final Logger logger = Logger.getLogger(ContentSafetyServiceImpl.class);
	
	@Resource(name="tencentImageAuditService")
	private TencentImageAuditService tencentImageAuditService;
	
	@Override
	public boolean containsSensitiveWord(String content) {
		if(content == null || content.trim().isEmpty()) {
			return false;
		}
		return SensitiveWordFilter.getInstance().isContaintSensitiveWord(content, SensitiveWordFilter.maxMatchType);
	}

	@Override
	public Set<String> findSensitiveWords(String content) {
		if(content == null || content.trim().isEmpty()) {
			return null;
		}
		return SensitiveWordFilter.getInstance().getSensitiveWord(content, SensitiveWordFilter.maxMatchType);
	}

	@Override
	public String filterSensitiveWords(String content) {
		return filterSensitiveWords(content, "*");
	}

	@Override
	public String filterSensitiveWords(String content, String replaceChar) {
		if(content == null || content.trim().isEmpty()) {
			return content;
		}
		if(replaceChar == null || replaceChar.isEmpty()) {
			replaceChar = "*";
		}
		return SensitiveWordFilter.getInstance().replaceSensitiveWord(content, SensitiveWordFilter.maxMatchType, replaceChar);
	}

	@Override
	public ContentSafetyResult checkContent(String content) {
		ContentSafetyResult result = new ContentSafetyResult();
		
		if(content == null || content.trim().isEmpty()) {
			result.setSafe(true);
			result.setContainsSensitive(false);
			result.setRiskLevel(ContentSafetyResult.RISK_LEVEL_NORMAL);
			result.setSuggestion(ContentSafetyResult.SUGGESTION_PASS);
			return result;
		}
		
		Set<String> sensitiveWords = findSensitiveWords(content);
		
		if(sensitiveWords != null && !sensitiveWords.isEmpty()) {
			result.setContainsSensitive(true);
			result.setSensitiveWords(sensitiveWords);
			result.setSafe(false);
			
			String filteredContent = filterSensitiveWords(content);
			result.setFilteredContent(filteredContent);
			
			int sensitiveCount = sensitiveWords.size();
			
			if(sensitiveCount >= 5) {
				result.setRiskLevel(ContentSafetyResult.RISK_LEVEL_HIGH);
				result.setSuggestion(ContentSafetyResult.SUGGESTION_BLOCK);
			} else if(sensitiveCount >= 3) {
				result.setRiskLevel(ContentSafetyResult.RISK_LEVEL_MEDIUM);
				result.setSuggestion(ContentSafetyResult.SUGGESTION_REVIEW);
			} else {
				result.setRiskLevel(ContentSafetyResult.RISK_LEVEL_LOW);
				result.setSuggestion(ContentSafetyResult.SUGGESTION_REVIEW);
			}
			
			logger.warn("检测到敏感内容: " + sensitiveWords + "，风险等级: " + result.getRiskLevel());
		} else {
			result.setSafe(true);
			result.setContainsSensitive(false);
			result.setFilteredContent(content);
			result.setRiskLevel(ContentSafetyResult.RISK_LEVEL_NORMAL);
			result.setSuggestion(ContentSafetyResult.SUGGESTION_PASS);
		}
		
		return result;
	}

	@Override
	public ImageSafetyResult checkImage(String imagePath) {
		if(tencentImageAuditService != null) {
			return tencentImageAuditService.checkImage(imagePath);
		}
		
		ImageSafetyResult result = new ImageSafetyResult();
		result.setSafe(true);
		result.setSuggestion(ImageSafetyResult.SUGGESTION_PASS);
		result.setRiskLevel(ImageSafetyResult.RISK_LEVEL_NORMAL);
		result.setErrorMessage("腾讯云图片审核服务未配置");
		
		logger.warn("腾讯云图片审核服务未配置，跳过图片审核");
		return result;
	}

	@Override
	public ImageSafetyResult checkImageByUrl(String imageUrl) {
		if(tencentImageAuditService != null) {
			return tencentImageAuditService.checkImageByUrl(imageUrl);
		}
		
		ImageSafetyResult result = new ImageSafetyResult();
		result.setSafe(true);
		result.setSuggestion(ImageSafetyResult.SUGGESTION_PASS);
		result.setRiskLevel(ImageSafetyResult.RISK_LEVEL_NORMAL);
		result.setErrorMessage("腾讯云图片审核服务未配置");
		
		logger.warn("腾讯云图片审核服务未配置，跳过图片审核");
		return result;
	}
	
	public void reloadSensitiveWords() {
		SensitiveWordFilter.getInstance().reloadSensitiveWords();
		logger.info("敏感词库已重新加载");
	}
}
