package com.xianyu.orm;

import java.util.Date;

/**
 * 竞价表
 * @author 
 *
 */
public class Bid implements java.io.Serializable {
    private Integer id;
    private Auction auction; // 所属拍卖
    private User bidder; // 竞价者
    private float bidPrice; // 竞价价格
    private Date bidTime; // 竞价时间
    private boolean isAutoBid; // 是否是自动出价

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

    public User getBidder() {
        return bidder;
    }

    public void setBidder(User bidder) {
        this.bidder = bidder;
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

    public boolean isAutoBid() {
        return isAutoBid;
    }

    public void setAutoBid(boolean isAutoBid) {
        this.isAutoBid = isAutoBid;
    }
}
