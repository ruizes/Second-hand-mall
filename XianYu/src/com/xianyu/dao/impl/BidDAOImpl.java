package com.xianyu.dao.impl;

import com.xianyu.dao.BidDAO;
import com.xianyu.orm.Bid;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("bidDAO")
public class BidDAOImpl extends BaseDaoImpl<Bid> implements BidDAO {
    @Override
    public List<Bid> findByAuctionId(Long auctionId) {
        String hql = "from Bid where auction.id = ? order by bidTime desc";
        return getSession().createQuery(hql).setParameter(0, auctionId).list();
    }

    @Override
    public Bid findByAuctionAndUser(Long auctionId, Long userId) {
        String hql = "from Bid where auction.id = ? and user.id = ?";
        List<Bid> bids = getSession().createQuery(hql).setParameter(0, auctionId).setParameter(1, userId).list();
        return bids.isEmpty() ? null : bids.get(0);
    }

    @Override
    public Bid findHighestBid(Long auctionId) {
        String hql = "from Bid where auction.id = ? order by bidPrice desc";
        List<Bid> bids = getSession().createQuery(hql).setParameter(0, auctionId).setMaxResults(1).list();
        return bids.isEmpty() ? null : bids.get(0);
    }
}
