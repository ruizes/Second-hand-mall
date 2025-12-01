package com.xianyu.orm;

import java.util.Date;

/**
 * 出价表
 * @author 
 *
 */
public class Bid implements java.io.Serializable {
	private Integer id;
	private Auction auction;
	private User user;
	private float bidPrice; // 出价
	private Date bidTime; // 出价时间
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Auction getAuction() {
		return auction;
	}
	public void setAuction(Auction auction) {
		this.auction = auction;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public float getBidPrice() {
		return bidPrice;
	}
	public void setBidPrice(float bidPrice) {
		this.bidPrice = bidPrice;
	}
	public Date getBidTime() {
		return bidTime;
	}
	public void setBidTime(Date bidTime) {
		this.bidTime = bidTime;
	}
	
}