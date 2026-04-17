package com.xianyu.service;

import java.util.Set;

public interface ContentSafetyService {
	
	boolean containsSensitiveWord(String content);
	
	Set<String> findSensitiveWords(String content);
	
	String filterSensitiveWords(String content);
	
	String filterSensitiveWords(String content, String replaceChar);
	
	ContentSafetyResult checkContent(String content);
	
	ImageSafetyResult checkImage(String imagePath);
	
	ImageSafetyResult checkImageByUrl(String imageUrl);
}
