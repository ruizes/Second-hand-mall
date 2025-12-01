package com.xianyu.service;

import com.xianyu.orm.Auction;
import com.xianyu.orm.Bid;
import java.util.List;

public interface AuctionService {
    // 保存拍卖
    void save(Auction auction);
    
    // 更新拍卖
    void update(Auction auction);
    
    // 删除拍卖
    void delete(Long id);
    
    // 根据ID查询拍卖
    Auction findById(Long id);
    
    // 根据状态查询拍卖
    List<Auction> findByStatus(String status);
    
    // 查询即将结束的拍卖
    List<Auction> findEndingSoon();
    
    // 查询用户参与的拍卖
    List<Auction> findByParticipant(Long userId);
    
    // 查询用户发起的拍卖
    List<Auction> findByCreator(Long userId);
    
    // 出价
    void bid(Bid bid);
    
    // 结束拍卖
    void endAuction(Long auctionId);
    
    // 自动结束所有已到期的拍卖
    void autoEndAuctions();
}
