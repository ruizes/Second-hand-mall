package com.xianyu.dao;

import java.util.List;

import com.xianyu.orm.Auction;
import com.xianyu.orm.Bid;

/**
 * 拍卖DAO接口
 * @author 
 *
 */
public interface AuctionDao {
    /**
     * 保存拍卖信息
     * @param auction 拍卖信息
     */
    void saveAuction(Auction auction);

    /**
     * 更新拍卖信息
     * @param auction 拍卖信息
     */
    void updateAuction(Auction auction);

    /**
     * 根据ID获取拍卖信息
     * @param id 拍卖ID
     * @return 拍卖信息
     */
    Auction getAuctionById(Integer id);

    /**
     * 获取所有拍卖信息
     * @return 拍卖信息列表
     */
    List<Auction> getAllAuctions();

    /**
     * 获取正在进行的拍卖信息
     * @return 正在进行的拍卖信息列表
     */
    List<Auction> getActiveAuctions();

    /**
     * 获取已完成的拍卖信息
     * @return 已完成的拍卖信息列表
     */
    List<Auction> getCompletedAuctions();

    /**
     * 根据商品ID获取拍卖信息
     * @param commodityId 商品ID
     * @return 拍卖信息
     */
    Auction getAuctionByCommodityId(Integer commodityId);

    /**
     * 根据卖家ID获取拍卖信息
     * @param sellerId 卖家ID
     * @return 拍卖信息列表
     */
    List<Auction> getAuctionsBySellerId(Integer sellerId);

    /**
     * 根据买家ID获取参与的拍卖信息
     * @param bidderId 买家ID
     * @return 拍卖信息列表
     */
    List<Auction> getAuctionsByBidderId(Integer bidderId);

    /**
     * 保存竞价信息
     * @param bid 竞价信息
     */
    void saveBid(Bid bid);

    /**
     * 更新竞价信息
     * @param bid 竞价信息
     */
    void updateBid(Bid bid);

    /**
     * 根据ID获取竞价信息
     * @param id 竞价ID
     * @return 竞价信息
     */
    Bid getBidById(Integer id);

    /**
     * 根据拍卖ID获取所有竞价信息
     * @param auctionId 拍卖ID
     * @return 竞价信息列表
     */
    List<Bid> getBidsByAuctionId(Integer auctionId);

    /**
     * 根据拍卖ID获取最高竞价
     * @param auctionId 拍卖ID
     * @return 最高竞价信息
     */
    Bid getHighestBidByAuctionId(Integer auctionId);

    /**
     * 根据买家ID获取所有竞价信息
     * @param bidderId 买家ID
     * @return 竞价信息列表
     */
    List<Bid> getBidsByBidderId(Integer bidderId);
}
