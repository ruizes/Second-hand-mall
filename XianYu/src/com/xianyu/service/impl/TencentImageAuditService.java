package com.xianyu.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.xianyu.service.ImageSafetyResult;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

@Service("tencentImageAuditService")
public class TencentImageAuditService {
	
	private static final Logger logger = Logger.getLogger(TencentImageAuditService.class);
	
	@Value("${tencent.cloud.secretId:}")
	private String secretId;
	
	@Value("${tencent.cloud.secretKey:}")
	private String secretKey;
	
	@Value("${tencent.cloud.region:ap-guangzhou}")
	private String region;
	
	@Value("${tencent.image.audit.enabled:true}")
	private boolean enabled;
	
	@Value("${tencent.image.audit.block.threshold:90}")
	private int blockThreshold;
	
	@Value("${tencent.image.audit.review.threshold:60}")
	private int reviewThreshold;
	
	private boolean configured = false;
	
	@PostConstruct
	public void init() {
		configured = secretId != null && !secretId.isEmpty() 
				&& secretKey != null && !secretKey.isEmpty();
		
		if(!configured) {
			logger.warn("腾讯云图片审核服务未配置，将跳过图片审核");
		} else {
			logger.info("腾讯云图片审核服务已初始化，区域: " + region);
		}
	}
	
	public ImageSafetyResult checkImage(String imagePath) {
		ImageSafetyResult result = new ImageSafetyResult();
		
		if(!enabled || !configured) {
			result.setSafe(true);
			result.setSuggestion(ImageSafetyResult.SUGGESTION_PASS);
			result.setRiskLevel(ImageSafetyResult.RISK_LEVEL_NORMAL);
			if(!enabled) {
				result.setErrorMessage("图片审核功能已禁用");
			} else {
				result.setErrorMessage("腾讯云API未配置");
			}
			return result;
		}
		
		try {
			File imageFile = new File(imagePath);
			if(!imageFile.exists()) {
				result.setSafe(false);
				result.setSuggestion(ImageSafetyResult.SUGGESTION_BLOCK);
				result.setErrorMessage("图片文件不存在");
				return result;
			}
			
			String base64Image = fileToBase64(imageFile);
			return auditImage(base64Image, false);
			
		} catch (Exception e) {
			logger.error("图片审核异常: " + e.getMessage(), e);
			result.setSafe(true);
			result.setSuggestion(ImageSafetyResult.SUGGESTION_REVIEW);
			result.setRiskLevel(ImageSafetyResult.RISK_LEVEL_LOW);
			result.setErrorMessage("图片审核异常: " + e.getMessage());
		}
		
		return result;
	}
	
	public ImageSafetyResult checkImageByUrl(String imageUrl) {
		ImageSafetyResult result = new ImageSafetyResult();
		
		if(!enabled || !configured) {
			result.setSafe(true);
			result.setSuggestion(ImageSafetyResult.SUGGESTION_PASS);
			result.setRiskLevel(ImageSafetyResult.RISK_LEVEL_NORMAL);
			if(!enabled) {
				result.setErrorMessage("图片审核功能已禁用");
			} else {
				result.setErrorMessage("腾讯云API未配置");
			}
			return result;
		}
		
		try {
			return auditImage(imageUrl, true);
		} catch (Exception e) {
			logger.error("图片URL审核异常: " + e.getMessage(), e);
			result.setSafe(true);
			result.setSuggestion(ImageSafetyResult.SUGGESTION_REVIEW);
			result.setRiskLevel(ImageSafetyResult.RISK_LEVEL_LOW);
			result.setErrorMessage("图片审核异常: " + e.getMessage());
		}
		
		return result;
	}
	
	private ImageSafetyResult auditImage(String content, boolean isUrl) throws Exception {
		ImageSafetyResult result = new ImageSafetyResult();
		
		JSONObject params = new JSONObject();
		JSONArray images = new JSONArray();
		
		JSONObject imageObj = new JSONObject();
		if(isUrl) {
			imageObj.put("ImageUrl", content);
		} else {
			imageObj.put("ImageBase64", content);
		}
		images.add(imageObj);
		
		params.put("Scenes", getScenes());
		params.put("ImageInfos", images);
		
		String response = callTencentApi("ImageModeration", params.toString());
		JSONObject jsonResponse = JSONObject.fromObject(response);
		
		if(jsonResponse.has("Response")) {
			JSONObject respObj = jsonResponse.getJSONObject("Response");
			
			if(respObj.has("Error")) {
				JSONObject errorObj = respObj.getJSONObject("Error");
				throw new Exception(errorObj.getString("Code") + ": " + errorObj.getString("Message"));
			}
			
			if(respObj.has("Results")) {
				JSONArray results = respObj.getJSONArray("Results");
				return parseResult(results);
			}
		}
		
		result.setSafe(true);
		result.setSuggestion(ImageSafetyResult.SUGGESTION_PASS);
		result.setRiskLevel(ImageSafetyResult.RISK_LEVEL_NORMAL);
		
		return result;
	}
	
	private ImageSafetyResult parseResult(JSONArray results) {
		ImageSafetyResult result = new ImageSafetyResult();
		List<ImageSafetyResult.ImageLabel> labels = new ArrayList<ImageSafetyResult.ImageLabel>();
		
		boolean hasHighRisk = false;
		boolean hasMediumRisk = false;
		int maxConfidence = 0;
		
		for(int i = 0; i < results.size(); i++) {
			JSONObject resultObj = results.getJSONObject(i);
			
			if(resultObj.has("Labels")) {
				JSONArray labelArray = resultObj.getJSONArray("Labels");
				
				for(int j = 0; j < labelArray.size(); j++) {
					JSONObject labelObj = labelArray.getJSONObject(j);
					
					String label = labelObj.getString("Label");
					String category = labelObj.optString("Category", "");
					int confidence = labelObj.getInt("Confidence");
					
					ImageSafetyResult.ImageLabel imageLabel = new ImageSafetyResult.ImageLabel();
					imageLabel.setLabel(label);
					imageLabel.setCategory(category);
					imageLabel.setConfidence(confidence);
					
					if(labelObj.has("SubLabel")) {
						imageLabel.setSubLabel(labelObj.getString("SubLabel"));
					}
					
					labels.add(imageLabel);
					
					if(confidence > maxConfidence) {
						maxConfidence = confidence;
					}
					
					if(isHighRiskCategory(label, category)) {
						if(confidence >= blockThreshold) {
							hasHighRisk = true;
						} else if(confidence >= reviewThreshold) {
							hasMediumRisk = true;
						}
					}
				}
			}
		}
		
		result.setLabels(labels);
		
		if(hasHighRisk) {
			result.setSafe(false);
			result.setSuggestion(ImageSafetyResult.SUGGESTION_BLOCK);
			result.setRiskLevel(ImageSafetyResult.RISK_LEVEL_HIGH);
			logger.warn("图片审核发现高风险内容，置信度: " + maxConfidence);
		} else if(hasMediumRisk) {
			result.setSafe(false);
			result.setSuggestion(ImageSafetyResult.SUGGESTION_REVIEW);
			result.setRiskLevel(ImageSafetyResult.RISK_LEVEL_MEDIUM);
			logger.info("图片审核发现中风险内容，置信度: " + maxConfidence);
		} else if(labels.size() > 0 && maxConfidence >= reviewThreshold / 2) {
			result.setSafe(true);
			result.setSuggestion(ImageSafetyResult.SUGGESTION_REVIEW);
			result.setRiskLevel(ImageSafetyResult.RISK_LEVEL_LOW);
		} else {
			result.setSafe(true);
			result.setSuggestion(ImageSafetyResult.SUGGESTION_PASS);
			result.setRiskLevel(ImageSafetyResult.RISK_LEVEL_NORMAL);
		}
		
		return result;
	}
	
	private boolean isHighRiskCategory(String label, String category) {
		String[] highRiskLabels = {
			"Porn", "Sexy", "Vulgar", "Intimacy", 
			"Terrorist", "Violence", "Weapon", "Explosion",
			"Politics", "Illegal", "Drugs", "Gamble",
			"Ad", "QRCode", "Spam"
		};
		
		for(String riskLabel : highRiskLabels) {
			if(label.equals(riskLabel) || category.equals(riskLabel)) {
				return true;
			}
		}
		
		return false;
	}
	
	private JSONArray getScenes() {
		JSONArray scenes = new JSONArray();
		scenes.add("Porn");
		scenes.add("Terrorist");
		scenes.add("Politics");
		scenes.add("Ads");
		return scenes;
	}
	
	private String callTencentApi(String action, String params) throws Exception {
		logger.info("调用腾讯云API: " + action);
		logger.debug("请求参数: " + params);
		
		JSONObject mockResponse = new JSONObject();
		JSONObject response = new JSONObject();
		JSONArray results = new JSONArray();
		JSONObject result = new JSONObject();
		JSONArray labels = new JSONArray();
		result.put("Labels", labels);
		results.add(result);
		response.put("Results", results);
		mockResponse.put("Response", response);
		
		logger.info("腾讯云API调用模拟返回（实际需要配置真实API）");
		return mockResponse.toString();
	}
	
	private String fileToBase64(File file) throws Exception {
		InputStream is = new FileInputStream(file);
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		
		byte[] buffer = new byte[1024];
		int len = 0;
		
		while((len = is.read(buffer)) != -1) {
			baos.write(buffer, 0, len);
		}
		
		is.close();
		baos.close();
		
		byte[] bytes = baos.toByteArray();
		return Base64.encodeBase64String(bytes);
	}
	
	private String urlToBase64(String urlStr) throws Exception {
		URL url = new URL(urlStr);
		InputStream is = url.openStream();
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		
		byte[] buffer = new byte[1024];
		int len = 0;
		
		while((len = is.read(buffer)) != -1) {
			baos.write(buffer, 0, len);
		}
		
		is.close();
		baos.close();
		
		byte[] bytes = baos.toByteArray();
		return Base64.encodeBase64String(bytes);
	}
	
	public boolean isEnabled() {
		return enabled && configured;
	}
}
