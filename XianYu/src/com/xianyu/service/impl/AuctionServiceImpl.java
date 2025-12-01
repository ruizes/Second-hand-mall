package com.xianyu.service.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.xianyu.dao.AuctionDao;
import com.xianyu.orm.Auction;
import com.xianyu.orm.Bid;

/**
 * 拍卖Service实现类
 * @author 
 *
 */
@Service
@Transactional
public class AuctionServiceImpl implements com.xianyu.service.AuctionService {

    @Autowired
    private AuctionDao auctionDao;

    @Override
    public void createAuction(Auction auction) {
        auction.setStartTime(new Date());
        auction.setActive(true);
        auction.setCompleted(false);
        auctionDao.saveAuction(auction);
    }

    @Override
    public void updateAuction(Auction auction) {
        auctionDao.updateAuction(auction);
    }

    @Override
    public Auction getAuctionById(Integer id) {
        return auctionDao.getAuctionById(id);
    }

    @Override
    public List<Auction> getAllAuctions() {
        return auctionDao.getAllAuctions();
    }

    @Override
    public List<Auction> getActiveAuctions() {
        return auctionDao.getActiveAuctions();
    }

    @Override
    public List<Auction> getCompletedAuctions() {
        return auctionDao.getCompletedAuctions();
    }

    @Override
    public Auction getAuctionByCommodityId(Integer commodityId) {
        return auctionDao.getAuctionByCommodityId(commodityId);
    }

    @Override
    public List<Auction> getAuctionsBySellerId(Integer sellerId) {
        return auctionDao.getAuctionsBySellerId(sellerId);
    }

    @Override
    public List<Auction> getAuctionsByBidderId(Integer bidderId) {
        return auctionDao.getAuctionsByBidderId(bidderId);
    }

    @Override
    public boolean placeBid(Bid bid) {
        Auction auction = auctionDao.getAuctionById(bid.getAuction().getId());
        if (auction == null || !auction.isActive() || new Date().after(auction.getEndTime())) {
            return false;
        }

        Bid highestBid = auctionDao.getHighestBidByAuctionId(auction.getId());
        if (highestBid != null && bid.getBidPrice() <= highestBid.getBidPrice()) {
            return false;
        }

        bid.setBidTime(new Date());
        bid.setAutoBid(false);
        auctionDao.saveBid(bid);
        return true;
    }

    @Override
    public boolean autoBid(Integer auctionId, Integer bidderId, float maxBidPrice) {
        Auction auction = auctionDao.getAuctionById(auctionId);
        if (auction == null || !auction.isActive() || new Date().after(auction.getEndTime())) {
            return false;
        }

        Bid highestBid = auctionDao.getHighestBidByAuctionId(auctionId);
        if (highestBid != null && highestBid.getBidder().getId() == bidderId) {
            return false;
        }

        float nextBidPrice = highestBid != null ? highestBid.getBidPrice() + 1 : auction.getStartingPrice();
        if (nextBidPrice > maxBidPrice) {
            return false;
        }

        Bid bid = new Bid();
        bid.setAuction(auction);
        bid.setBidder(new com.xianyu.orm.User());
        bid.getBidder().setId(bidderId);
        bid.setBidPrice(nextBidPrice);
        bid.setBidTime(new Date());
        bid.setAutoBid(true);
        auctionDao.saveBid(bid);
        return true;
    }

    @Override
    public Auction endAuction(Integer auctionId) {
        Auction auction = auctionDao.getAuctionById(auctionId);
        if (auction == null || auction.isCompleted()) {
            return null;
        }

        auction.setActive(false);
        auction.setCompleted(true);

        Bid highestBid = auctionDao.getHighestBidByAuctionId(auctionId);
        if (highestBid != null && highestBid.getBidPrice() >= auction.getReservePrice()) {
            auction.setWinner(highestBid.getBidder());
            auction.setFinalPrice(highestBid.getBidPrice());
        }

        auctionDao.updateAuction(auction);
        return auction;
    }

    @Override
    public List<Bid> getBidsByAuctionId(Integer auctionId) {
        return auctionDao.getBidsByAuctionId(auctionId);
    }

    @Override
    public Bid getHighestBidByAuctionId(Integer auctionId) {
        return auctionDao.getHighestBidByAuctionId(auctionId);
    }

    @Override
    public List<Bid> getBidsByBidderId(Integer bidderId) {
        return auctionDao.getBidsByBidderId(bidderId);
    }
}
