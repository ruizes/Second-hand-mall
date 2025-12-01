package com.xianyu.orm;

import java.util.Date;

/**
 * 信用评价表
 * @author 
 *
 */
public class CreditEvaluation implements java.io.Serializable {
	private Integer id;
	private Orders order;
	private User evaluator; // 评价者
	private User evaluatee; // 被评价者
	private int score; // 评分（1-5）
	private String comment; // 评价内容
	private Date evaluationTime; // 评价时间
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Orders getOrder() {
		return order;
	}
	public void setOrder(Orders order) {
		this.order = order;
	}
	public User getEvaluator() {
		return evaluator;
	}
	public void setEvaluator(User evaluator) {
		this.evaluator = evaluator;
	}
	public User getEvaluatee() {
		return evaluatee;
	}
	public void setEvaluatee(User evaluatee) {
		this.evaluatee = evaluatee;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	public Date getEvaluationTime() {
		return evaluationTime;
	}
	public void setEvaluationTime(Date evaluationTime) {
		this.evaluationTime = evaluationTime;
	}
	
}