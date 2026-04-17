package com.xianyu.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.hibernate.Query;
import org.hibernate.Session;
import org.springframework.orm.hibernate4.support.HibernateDaoSupport;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.xianyu.orm.ChatMessage;
import com.xianyu.orm.Commodity;
import com.xianyu.orm.User;
import com.xianyu.service.ChatMessageService;
import com.xianyu.service.ContentSafetyResult;
import com.xianyu.service.ContentSafetyService;
import com.xianyu.service.ImageSafetyResult;

@Service("chatMessageService")
@Transactional
public class ChatMessageServiceImpl extends HibernateDaoSupport implements ChatMessageService {
	
	private static final Logger logger = Logger.getLogger(ChatMessageServiceImpl.class);
	
	@Resource
	private ContentSafetyService contentSafetyService;
	
	@Resource
	public void setSessionFactory(org.hibernate.SessionFactory sessionFactory) {
		super.setSessionFactory(sessionFactory);
	}

	@Override
	public ChatMessage saveMessage(ChatMessage message) {
		if(message.getSendTime() == null) {
			message.setSendTime(new Date());
		}
		getHibernateTemplate().save(message);
		return message;
	}

	@Override
	public ChatMessage getById(Integer id) {
		return getHibernateTemplate().get(ChatMessage.class, id);
	}

	@Override
	public List<ChatMessage> getChatHistory(Integer senderId, Integer receiverId, Integer commodityId) {
		return getChatHistory(senderId, receiverId, commodityId, 1, 100);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ChatMessage> getChatHistory(Integer senderId, Integer receiverId, Integer commodityId, int page, int pageSize) {
		String hql = "FROM ChatMessage m WHERE m.deleted = false AND " +
				"((m.sender.id = ? AND m.receiver.id = ?) OR (m.sender.id = ? AND m.receiver.id = ?))";
		
		List<Object> params = new ArrayList<Object>();
		params.add(senderId);
		params.add(receiverId);
		params.add(receiverId);
		params.add(senderId);
		
		if(commodityId != null) {
			hql += " AND m.commodity.id = ?";
			params.add(commodityId);
		}
		
		hql += " ORDER BY m.sendTime ASC";
		
		Session session = getSessionFactory().getCurrentSession();
		Query query = session.createQuery(hql);
		
		for(int i = 0; i < params.size(); i++) {
			query.setParameter(i, params.get(i));
		}
		
		query.setFirstResult((page - 1) * pageSize);
		query.setMaxResults(pageSize);
		
		return query.list();
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ChatMessage> getUnreadMessages(Integer receiverId) {
		String hql = "FROM ChatMessage m WHERE m.receiver.id = ? AND m.read = false AND m.deleted = false ORDER BY m.sendTime ASC";
		return (List<ChatMessage>) getHibernateTemplate().find(hql, receiverId);
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<ChatMessage> getUnreadMessages(Integer receiverId, Integer senderId) {
		String hql = "FROM ChatMessage m WHERE m.receiver.id = ? AND m.sender.id = ? AND m.read = false AND m.deleted = false ORDER BY m.sendTime ASC";
		return (List<ChatMessage>) getHibernateTemplate().find(hql, receiverId, senderId);
	}

	@Override
	public int countUnreadMessages(Integer receiverId) {
		String hql = "SELECT COUNT(*) FROM ChatMessage m WHERE m.receiver.id = ? AND m.read = false AND m.deleted = false";
		Long count = (Long) getHibernateTemplate().find(hql, receiverId).get(0);
		return count.intValue();
	}

	@Override
	public int countUnreadMessages(Integer receiverId, Integer senderId) {
		String hql = "SELECT COUNT(*) FROM ChatMessage m WHERE m.receiver.id = ? AND m.sender.id = ? AND m.read = false AND m.deleted = false";
		Long count = (Long) getHibernateTemplate().find(hql, receiverId, senderId).get(0);
		return count.intValue();
	}

	@Override
	public void markAsRead(Integer messageId) {
		ChatMessage message = getById(messageId);
		if(message != null) {
			message.setRead(true);
			message.setReadTime(new Date());
			getHibernateTemplate().update(message);
		}
	}

	@Override
	public void markAsRead(Integer senderId, Integer receiverId) {
		List<ChatMessage> unreadMessages = getUnreadMessages(receiverId, senderId);
		Date now = new Date();
		for(ChatMessage message : unreadMessages) {
			message.setRead(true);
			message.setReadTime(now);
			getHibernateTemplate().update(message);
		}
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<Object[]> getRecentChats(Integer userId) {
		String sql = "SELECT " +
				"m.id, m.sender_id, m.receiver_id, m.commodity_id, m.content, m.image_url, m.message_type, m.send_time, m.is_read, " +
				"s.username as sender_name, r.username as receiver_name, " +
				"c.name as commodity_name, c.imgUrl as commodity_img, " +
				"(SELECT COUNT(*) FROM chat_message um WHERE um.receiver_id = ? AND um.sender_id = CASE WHEN m.sender_id = ? THEN m.receiver_id ELSE m.sender_id END AND um.is_read = 0) as unread_count " +
				"FROM chat_message m " +
				"LEFT JOIN user s ON m.sender_id = s.id " +
				"LEFT JOIN user r ON m.receiver_id = r.id " +
				"LEFT JOIN commodity c ON m.commodity_id = c.id " +
				"WHERE m.id IN ( " +
				"    SELECT MAX(inner_m.id) FROM chat_message inner_m " +
				"    WHERE (inner_m.sender_id = ? OR inner_m.receiver_id = ?) AND inner_m.is_deleted = 0 " +
				"    GROUP BY CASE WHEN inner_m.sender_id = ? THEN inner_m.receiver_id ELSE inner_m.sender_id END, inner_m.commodity_id " +
				") " +
				"ORDER BY m.send_time DESC";
		
		Session session = getSessionFactory().getCurrentSession();
		Query query = session.createSQLQuery(sql);
		query.setParameter(0, userId);
		query.setParameter(1, userId);
		query.setParameter(2, userId);
		query.setParameter(3, userId);
		query.setParameter(4, userId);
		
		return query.list();
	}

	@Override
	public void deleteMessage(Integer messageId) {
		ChatMessage message = getById(messageId);
		if(message != null) {
			message.setDeleted(true);
			getHibernateTemplate().update(message);
		}
	}

	@Override
	public void deleteChat(Integer senderId, Integer receiverId, Integer commodityId) {
		Session session = getSessionFactory().getCurrentSession();
		
		String hql = "UPDATE ChatMessage m SET m.deleted = true WHERE " +
				"((m.sender.id = ? AND m.receiver.id = ?) OR (m.sender.id = ? AND m.receiver.id = ?))";
		
		if(commodityId != null) {
			hql += " AND m.commodity.id = ?";
		}
		
		Query query = session.createQuery(hql);
		query.setParameter(0, senderId);
		query.setParameter(1, receiverId);
		query.setParameter(2, receiverId);
		query.setParameter(3, senderId);
		
		if(commodityId != null) {
			query.setParameter(4, commodityId);
		}
		
		query.executeUpdate();
	}

	@Override
	public ChatMessage sendTextMessage(Integer senderId, Integer receiverId, Integer commodityId, String content) {
		ChatMessage message = new ChatMessage();
		
		User sender = getHibernateTemplate().get(User.class, senderId);
		User receiver = getHibernateTemplate().get(User.class, receiverId);
		
		if(sender == null || receiver == null) {
			logger.error("发送消息失败：用户不存在 senderId=" + senderId + ", receiverId=" + receiverId);
			return null;
		}
		
		message.setSender(sender);
		message.setReceiver(receiver);
		message.setMessageType(ChatMessage.MESSAGE_TYPE_TEXT);
		message.setContent(content);
		
		if(commodityId != null) {
			Commodity commodity = getHibernateTemplate().get(Commodity.class, commodityId);
			message.setCommodity(commodity);
		}
		
		ContentSafetyResult safetyResult = contentSafetyService.checkContent(content);
		
		if(safetyResult.shouldBlock()) {
			message.setSafetyStatus(ChatMessage.SAFETY_STATUS_BLOCKED);
			message.setRiskLevel(safetyResult.getRiskLevel());
			message.setSuggestion(safetyResult.getSuggestion());
			
			logger.warn("消息被拦截，包含敏感内容: " + safetyResult.getSensitiveWords());
			
			saveMessage(message);
			
			ChatMessage systemMsg = new ChatMessage();
			systemMsg.setSender(receiver);
			systemMsg.setReceiver(sender);
			systemMsg.setMessageType(ChatMessage.MESSAGE_TYPE_SYSTEM);
			systemMsg.setContent("【系统提示】您发送的消息包含违规内容，已被拦截。请遵守平台规则，文明交流。");
			systemMsg.setCommodity(message.getCommodity());
			systemMsg.setSafetyStatus(ChatMessage.SAFETY_STATUS_SAFE);
			
			saveMessage(systemMsg);
			
			return message;
		}
		
		if(safetyResult.isContainsSensitive()) {
			message.setSafetyStatus(ChatMessage.SAFETY_STATUS_FILTERED);
			message.setContent(safetyResult.getFilteredContent());
			message.setRiskLevel(safetyResult.getRiskLevel());
			message.setSuggestion(safetyResult.getSuggestion());
			
			logger.info("消息已过滤敏感词，原内容: " + content);
		} else {
			message.setSafetyStatus(ChatMessage.SAFETY_STATUS_SAFE);
			message.setRiskLevel(ContentSafetyResult.RISK_LEVEL_NORMAL);
			message.setSuggestion(ContentSafetyResult.SUGGESTION_PASS);
		}
		
		saveMessage(message);
		return message;
	}

	@Override
	public ChatMessage sendImageMessage(Integer senderId, Integer receiverId, Integer commodityId, String imageUrl) {
		ChatMessage message = new ChatMessage();
		
		User sender = getHibernateTemplate().get(User.class, senderId);
		User receiver = getHibernateTemplate().get(User.class, receiverId);
		
		if(sender == null || receiver == null) {
			logger.error("发送图片消息失败：用户不存在 senderId=" + senderId + ", receiverId=" + receiverId);
			return null;
		}
		
		message.setSender(sender);
		message.setReceiver(receiver);
		message.setMessageType(ChatMessage.MESSAGE_TYPE_IMAGE);
		message.setImageUrl(imageUrl);
		
		if(commodityId != null) {
			Commodity commodity = getHibernateTemplate().get(Commodity.class, commodityId);
			message.setCommodity(commodity);
		}
		
		ImageSafetyResult imageResult = contentSafetyService.checkImageByUrl(imageUrl);
		
		if(imageResult.shouldBlock()) {
			message.setSafetyStatus(ChatMessage.SAFETY_STATUS_BLOCKED);
			message.setRiskLevel(imageResult.getRiskLevel());
			message.setSuggestion(imageResult.getSuggestion());
			
			logger.warn("图片被拦截，风险等级: " + imageResult.getRiskLevel());
			
			saveMessage(message);
			
			ChatMessage systemMsg = new ChatMessage();
			systemMsg.setSender(receiver);
			systemMsg.setReceiver(sender);
			systemMsg.setMessageType(ChatMessage.MESSAGE_TYPE_SYSTEM);
			systemMsg.setContent("【系统提示】您发送的图片包含违规内容，已被拦截。请遵守平台规则，文明交流。");
			systemMsg.setCommodity(message.getCommodity());
			systemMsg.setSafetyStatus(ChatMessage.SAFETY_STATUS_SAFE);
			
			saveMessage(systemMsg);
			
			return message;
		}
		
		if(imageResult.shouldReview()) {
			message.setSafetyStatus(ChatMessage.SAFETY_STATUS_REVIEW);
			message.setRiskLevel(imageResult.getRiskLevel());
			message.setSuggestion(imageResult.getSuggestion());
			
			logger.info("图片需要人工审核，风险等级: " + imageResult.getRiskLevel());
		} else {
			message.setSafetyStatus(ChatMessage.SAFETY_STATUS_SAFE);
			message.setRiskLevel(ImageSafetyResult.RISK_LEVEL_NORMAL);
			message.setSuggestion(ImageSafetyResult.SUGGESTION_PASS);
		}
		
		saveMessage(message);
		return message;
	}
}
