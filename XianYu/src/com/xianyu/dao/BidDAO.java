package com.xianyu.dao;

import com.xianyu.orm.Bid;
import java.util.List;

public interface BidDAO extends BaseDao<Bid> {
    // 根据拍卖ID查询出价记录
    List<Bid> findByAuctionId(Long auctionId);
    
    // 查询用户在某个拍卖中的出价记录
    Bid findByAuctionAndUser(Long auctionId, Long userId);
    
    // 查询某个拍卖的最高出价
    Bid findHighestBid(Long auctionId);
}
