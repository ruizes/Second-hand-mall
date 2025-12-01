package com.xianyu.dao;

import com.xianyu.orm.Auction;
import java.util.List;

public interface AuctionDAO extends BaseDao<Auction> {
    // 根据状态查询拍卖
    List<Auction> findByStatus(String status);
    
    // 查询即将结束的拍卖
    List<Auction> findEndingSoon();
    
    // 查询用户参与的拍卖
    List<Auction> findByParticipant(Long userId);
    
    // 查询用户发起的拍卖
    List<Auction> findByCreator(Long userId);
}
