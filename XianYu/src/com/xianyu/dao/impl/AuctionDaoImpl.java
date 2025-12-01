package com.xianyu.dao.impl;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate4.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

import com.xianyu.dao.AuctionDao;
import com.xianyu.orm.Auction;
import com.xianyu.orm.Bid;

/**
 * 拍卖DAO实现类
 * @author 
 *
 */
@Repository
public class AuctionDaoImpl extends HibernateDaoSupport implements AuctionDao {

    @Autowired
    public void setSessionFactoryOverride(SessionFactory sessionFactory) {
        super.setSessionFactory(sessionFactory);
    }

    @Override
    public void saveAuction(Auction auction) {
        getHibernateTemplate().save(auction);
    }

    @Override
    public void updateAuction(Auction auction) {
        getHibernateTemplate().update(auction);
    }

    @Override
    public Auction getAuctionById(Integer id) {
        return getHibernateTemplate().get(Auction.class, id);
    }

    @Override
    public List<Auction> getAllAuctions() {
        return (List<Auction>) getHibernateTemplate().find("from Auction");
    }

    @Override
    public List<Auction> getActiveAuctions() {
        return (List<Auction>) getHibernateTemplate().find("from Auction where isActive = true");
    }

    @Override
    public List<Auction> getCompletedAuctions() {
        return (List<Auction>) getHibernateTemplate().find("from Auction where isCompleted = true");
    }

    @Override
    public Auction getAuctionByCommodityId(Integer commodityId) {
        List<Auction> auctions = (List<Auction>) getHibernateTemplate().find(
                "from Auction where commodity.id = ?", commodityId);
        return auctions.isEmpty() ? null : auctions.get(0);
    }

    @Override
    public List<Auction> getAuctionsBySellerId(Integer sellerId) {
        return (List<Auction>) getHibernateTemplate().find(
                "from Auction where seller.id = ?", sellerId);
    }

    @Override
    public List<Auction> getAuctionsByBidderId(Integer bidderId) {
        return (List<Auction>) getHibernateTemplate().find(
                "select distinct a from Auction a join a.bids b where b.bidder.id = ?", bidderId);
    }

    @Override
    public void saveBid(Bid bid) {
        getHibernateTemplate().save(bid);
    }

    @Override
    public void updateBid(Bid bid) {
        getHibernateTemplate().update(bid);
    }

    @Override
    public Bid getBidById(Integer id) {
        return getHibernateTemplate().get(Bid.class, id);
    }

    @Override
    public List<Bid> getBidsByAuctionId(Integer auctionId) {
        return (List<Bid>) getHibernateTemplate().find(
                "from Bid where auction.id = ? order by bidTime desc", auctionId);
    }

    @Override
    public Bid getHighestBidByAuctionId(Integer auctionId) {
        List<Bid> bids = (List<Bid>) getHibernateTemplate().find(
                "from Bid where auction.id = ? order by bidPrice desc", auctionId);
        return bids.isEmpty() ? null : bids.get(0);
    }

    @Override
    public List<Bid> getBidsByBidderId(Integer bidderId) {
        return (List<Bid>) getHibernateTemplate().find(
                "from Bid where bidder.id = ? order by bidTime desc", bidderId);
    }
}
