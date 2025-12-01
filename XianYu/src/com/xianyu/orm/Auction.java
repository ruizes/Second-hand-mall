package com.xianyu.orm;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * 拍卖表
 * @author 
 *
 */
public class Auction implements java.io.Serializable {
	private Integer id;
	private Commodity commodity;
	private float startPrice; // 起拍价
	private float currentPrice; // 当前价
	private Date startTime; // 拍卖开始时间
	private Date endTime; // 拍卖结束时间
	private int status; // 拍卖状态：0-未开始，1-进行中，2-已结束
	private User winner; // 获胜者
	private Set<Bid> bids = new HashSet<Bid>(); // 出价记录
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Commodity getCommodity() {
		return commodity;
	}
	public void setCommodity(Commodity commodity) {
		this.commodity = commodity;
	}
	public float getStartPrice() {
		return startPrice;
	}
	public void setStartPrice(float startPrice) {
		this.startPrice = startPrice;
	}
	public float getCurrentPrice() {
		return currentPrice;
	}
	public void setCurrentPrice(float currentPrice) {
		this.currentPrice = currentPrice;
	}
	public Date getStartTime() {
		return startTime;
	}
	public void setStartTime(Date startTime) {
		this.startTime = startTime;
	}
	public Date getEndTime() {
		return endTime;
	}
	public void setEndTime(Date endTime) {
		this.endTime = endTime;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public User getWinner() {
		return winner;
	}
	public void setWinner(User winner) {
		this.winner = winner;
	}
	public Set<Bid> getBids() {
		return bids;
	}
	public void setBids(Set<Bid> bids) {
		this.bids = bids;
	}
	
}