package com.xianyu.dao.impl;

import com.xianyu.dao.AuctionDAO;
import com.xianyu.orm.Auction;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("auctionDAO")
public class AuctionDAOImpl extends BaseDaoImpl<Auction> implements AuctionDAO {
    @Override
    public List<Auction> findByStatus(String status) {
        String hql = "from Auction where status = ?";
        return getSession().createQuery(hql).setParameter(0, status).list();
    }

    @Override
    public List<Auction> findEndingSoon() {
        String hql = "from Auction where status = 'running' order by endTime asc";
        return getSession().createQuery(hql).setMaxResults(10).list();
    }

    @Override
    public List<Auction> findByParticipant(Long userId) {
        String hql = "select distinct a from Auction a join a.bids b where b.user.id = ?";
        return getSession().createQuery(hql).setParameter(0, userId).list();
    }

    @Override
    public List<Auction> findByCreator(Long userId) {
        String hql = "from Auction where commodity.user.id = ?";
        return getSession().createQuery(hql).setParameter(0, userId).list();
    }
}
