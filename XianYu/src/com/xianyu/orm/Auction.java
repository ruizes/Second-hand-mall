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
    private Commodity commodity; // 拍卖的商品
    private User seller; // 卖家
    private float startingPrice; // 起拍价
    private float reservePrice; // 保留价
    private Date startTime; // 拍卖开始时间
    private Date endTime; // 拍卖结束时间
    private boolean isActive; // 拍卖是否正在进行
    private boolean isCompleted; // 拍卖是否已完成
    private User winner; // 拍卖 winner
    private float finalPrice; // 最终成交价
    private Set<Bid> bids = new HashSet<Bid>(); // 所有竞价记录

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

    public User getSeller() {
        return seller;
    }

    public void setSeller(User seller) {
        this.seller = seller;
    }

    public float getStartingPrice() {
        return startingPrice;
    }

    public void setStartingPrice(float startingPrice) {
        this.startingPrice = startingPrice;
    }

    public float getReservePrice() {
        return reservePrice;
    }

    public void setReservePrice(float reservePrice) {
        this.reservePrice = reservePrice;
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

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    public User getWinner() {
        return winner;
    }

    public void setWinner(User winner) {
        this.winner = winner;
    }

    public float getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(float finalPrice) {
        this.finalPrice = finalPrice;
    }

    public Set<Bid> getBids() {
        return bids;
    }

    public void setBids(Set<Bid> bids) {
        this.bids = bids;
    }
}
