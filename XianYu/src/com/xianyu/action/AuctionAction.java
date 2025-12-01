package com.xianyu.action;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ActionSupport;
import com.xianyu.orm.Auction;
import com.xianyu.orm.Bid;
import com.xianyu.orm.Commodity;
import com.xianyu.orm.User;
import com.xianyu.service.AuctionService;

/**
 * 拍卖Action类
 * @author 
 *
 */
@Controller
@Scope("prototype")
public class AuctionAction extends ActionSupport {

    private static final long serialVersionUID = 1L;

    @Autowired
    private AuctionService auctionService;

    private Auction auction;
    private Bid bid;
    private List<Auction> auctionList;
    private List<Bid> bidList;
    private Integer auctionId;
    private Integer commodityId;
    private Integer bidderId;
    private float maxBidPrice;
    private String message;

    // 创建拍卖
    public String createAuction() {
        try {
            Commodity commodity = new Commodity();
            commodity.setId(commodityId);
            auction.setCommodity(commodity);

            User seller = new User();
            // 假设当前登录用户ID为1，实际应用中应该从session中获取
            seller.setId(1);
            auction.setSeller(seller);

            auctionService.createAuction(auction);
            message = "拍卖创建成功";
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            message = "拍卖创建失败";
            return ERROR;
        }
    }

    // 出价
    public String placeBid() {
        try {
            Auction auction = new Auction();
            auction.setId(auctionId);
            bid.setAuction(auction);

            User bidder = new User();
            // 假设当前登录用户ID为2，实际应用中应该从session中获取
            bidder.setId(2);
            bid.setBidder(bidder);

            boolean result = auctionService.placeBid(bid);
            if (result) {
                message = "出价成功";
            } else {
                message = "出价失败";
            }
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            message = "出价失败";
            return ERROR;
        }
    }

    // 自动出价
    public String autoBid() {
        try {
            boolean result = auctionService.autoBid(auctionId, bidderId, maxBidPrice);
            if (result) {
                message = "自动出价设置成功";
            } else {
                message = "自动出价设置失败";
            }
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            message = "自动出价设置失败";
            return ERROR;
        }
    }

    // 结束拍卖
    public String endAuction() {
        try {
            Auction resultAuction = auctionService.endAuction(auctionId);
            if (resultAuction != null) {
                if (resultAuction.getWinner() != null) {
                    message = "拍卖结束，赢家是：" + resultAuction.getWinner().getName() + ", 成交价：" + resultAuction.getFinalPrice();
                } else {
                    message = "拍卖结束，未达到保留价，流拍";
                }
            } else {
                message = "拍卖结束失败";
            }
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            message = "拍卖结束失败";
            return ERROR;
        }
    }

    // 获取所有拍卖
    public String getAllAuctions() {
        try {
            auctionList = auctionService.getAllAuctions();
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            return ERROR;
        }
    }

    // 获取正在进行的拍卖
    public String getActiveAuctions() {
        try {
            auctionList = auctionService.getActiveAuctions();
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            return ERROR;
        }
    }

    // 获取已完成的拍卖
    public String getCompletedAuctions() {
        try {
            auctionList = auctionService.getCompletedAuctions();
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            return ERROR;
        }
    }

    // 获取拍卖详情
    public String getAuctionDetail() {
        try {
            auction = auctionService.getAuctionById(auctionId);
            bidList = auctionService.getBidsByAuctionId(auctionId);
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            return ERROR;
        }
    }

    // Getters and Setters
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

    public List<Auction> getAuctionList() {
        return auctionList;
    }

    public void setAuctionList(List<Auction> auctionList) {
        this.auctionList = auctionList;
    }

    public List<Bid> getBidList() {
        return bidList;
    }

    public void setBidList(List<Bid> bidList) {
        this.bidList = bidList;
    }

    public Integer getAuctionId() {
        return auctionId;
    }

    public void setAuctionId(Integer auctionId) {
        this.auctionId = auctionId;
    }

    public Integer getCommodityId() {
        return commodityId;
    }

    public void setCommodityId(Integer commodityId) {
        this.commodityId = commodityId;
    }

    public Integer getBidderId() {
        return bidderId;
    }

    public void setBidderId(Integer bidderId) {
        this.bidderId = bidderId;
    }

    public float getMaxBidPrice() {
        return maxBidPrice;
    }

    public void setMaxBidPrice(float maxBidPrice) {
        this.maxBidPrice = maxBidPrice;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
