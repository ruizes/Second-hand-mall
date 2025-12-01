package com.xianyu.service.impl;

import com.xianyu.dao.AuctionDAO;
import com.xianyu.dao.BidDAO;
import com.xianyu.orm.Auction;
import com.xianyu.orm.Bid;
import com.xianyu.orm.User;
import com.xianyu.service.AuctionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Service("auctionService")
@Transactional
public class AuctionServiceImpl implements AuctionService {
    @Resource(name = "auctionDAO")
    private AuctionDAO auctionDAO;
    
    @Resource(name = "bidDAO")
    private BidDAO bidDAO;

    @Override
    public void save(Auction auction) {
        auctionDAO.save(auction);
    }

    @Override
    public void update(Auction auction) {
        auctionDAO.update(auction);
    }

    @Override
    public void delete(Long id) {
        auctionDAO.delete(id);
    }

    @Override
    public Auction findById(Long id) {
        return auctionDAO.findById(id);
    }

    @Override
    public List<Auction> findByStatus(String status) {
        return auctionDAO.findByStatus(status);
    }

    @Override
    public List<Auction> findEndingSoon() {
        return auctionDAO.findEndingSoon();
    }

    @Override
    public List<Auction> findByParticipant(Long userId) {
        return auctionDAO.findByParticipant(userId);
    }

    @Override
    public List<Auction> findByCreator(Long userId) {
        return auctionDAO.findByCreator(userId);
    }

    @Override
    public void bid(Bid bid) {
        Auction auction = auctionDAO.findById(bid.getAuction().getId());
        if (auction == null || !"running".equals(auction.getStatus())) {
            throw new RuntimeException("拍卖不存在或已结束");
        }
        if (bid.getBidPrice() <= auction.getCurrentPrice()) {
            throw new RuntimeException("出价必须高于当前价");
        }
        if (bid.getBidTime().after(auction.getEndTime())) {
            throw new RuntimeException("拍卖已结束，无法出价");
        }
        
        bidDAO.save(bid);
        auction.setCurrentPrice(bid.getBidPrice());
        auctionDAO.update(auction);
    }

    @Override
    public void endAuction(Long auctionId) {
        Auction auction = auctionDAO.findById(auctionId);
        if (auction == null || !"running".equals(auction.getStatus())) {
            return;
        }
        
        Bid highestBid = bidDAO.findHighestBid(auctionId);
        if (highestBid != null) {
            auction.setWinner(highestBid.getUser());
        }
        auction.setStatus("ended");
        auctionDAO.update(auction);
    }

    @Override
    public void autoEndAuctions() {
        List<Auction> runningAuctions = auctionDAO.findByStatus("running");
        Date now = new Date();
        for (Auction auction : runningAuctions) {
            if (now.after(auction.getEndTime())) {
                endAuction(auction.getId());
            }
        }
    }
}
