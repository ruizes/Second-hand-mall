package com.xianyu.action;

import com.xianyu.orm.Auction;
import com.xianyu.orm.Bid;
import com.xianyu.orm.User;
import com.xianyu.service.AuctionService;
import org.apache.struts2.ServletActionContext;
import org.springframework.stereotype.Controller;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Controller("auctionAction")
public class AuctionAction extends BaseAction {
    @Resource(name = "auctionService")
    private AuctionService auctionService;
    
    private Auction auction;
    private Bid bid;
    private List<Auction> auctions;
    private List<Auction> participatedAuctions;
    private List<Auction> createdAuctions;
    private Long id;
    private Double bidPrice;
    
    // 拍卖列表
    public String list() {
        auctions = auctionService.findByStatus("running");
        return "list";
    }
    
    // 拍卖详情
    public String details() {
        auction = auctionService.findById(id);
        return "details";
    }
    
    // 我的拍卖
    public String myAuction() {
        User user = (User) ServletActionContext.getRequest().getSession().getAttribute("user");
        participatedAuctions = auctionService.findByParticipant(user.getId());
        createdAuctions = auctionService.findByCreator(user.getId());
        return "myAuction";
    }
    
    // 出价
    public String bid() {
        User user = (User) ServletActionContext.getRequest().getSession().getAttribute("user");
        Auction auction = auctionService.findById(id);
        
        Bid newBid = new Bid();
        newBid.setAuction(auction);
        newBid.setUser(user);
        newBid.setBidPrice(bidPrice);
        newBid.setBidTime(new Date());
        
        try {
            auctionService.bid(newBid);
            addActionMessage("出价成功");
        } catch (RuntimeException e) {
            addActionError(e.getMessage());
        }
        
        return "bid";
    }
    
    // 结束拍卖
    public String endAuction() {
        auctionService.endAuction(id);
        addActionMessage("拍卖已结束");
        return "endAuction";
    }
    
    // 自动结束拍卖
    public String autoEndAuctions() {
        auctionService.autoEndAuctions();
        return "autoEndAuctions";
    }
    
    // getter和setter方法
    public Auction getAuction() {
        return auction;
    }
    
    public void setAuction(Auction auction) {
        this.auction = auction;
    }
    
    public Bid getBid() {
        return bid;
    }
    
    public void setBid(Bid bid) {
        this.bid = bid;
    }
    
    public List<Auction> getAuctions() {
        return auctions;
    }
    
    public void setAuctions(List<Auction> auctions) {
        this.auctions = auctions;
    }
    
    public List<Auction> getParticipatedAuctions() {
        return participatedAuctions;
    }
    
    public void setParticipatedAuctions(List<Auction> participatedAuctions) {
        this.participatedAuctions = participatedAuctions;
    }
    
    public List<Auction> getCreatedAuctions() {
        return createdAuctions;
    }
    
    public void setCreatedAuctions(List<Auction> createdAuctions) {
        this.createdAuctions = createdAuctions;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Double getBidPrice() {
        return bidPrice;
    }
    
    public void setBidPrice(Double bidPrice) {
        this.bidPrice = bidPrice;
    }
}
