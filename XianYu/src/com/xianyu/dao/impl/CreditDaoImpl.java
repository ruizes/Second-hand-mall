package com.xianyu.dao.impl;

import java.util.List;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate4.support.HibernateDaoSupport;
import org.springframework.stereotype.Repository;

import com.xianyu.dao.CreditDao;
import com.xianyu.orm.Credit;
import com.xianyu.orm.CreditRecord;

/**
 * 信用DAO实现类
 * @author 
 *
 */
@Repository
public class CreditDaoImpl extends HibernateDaoSupport implements CreditDao {

    @Autowired
    public void setSessionFactoryOverride(SessionFactory sessionFactory) {
        super.setSessionFactory(sessionFactory);
    }

    @Override
    public void saveCredit(Credit credit) {
        getHibernateTemplate().save(credit);
    }

    @Override
    public void updateCredit(Credit credit) {
        getHibernateTemplate().update(credit);
    }

    @Override
    public Credit getCreditById(Integer id) {
        return getHibernateTemplate().get(Credit.class, id);
    }

    @Override
    public Credit getCreditByUserId(Integer userId) {
        List<Credit> credits = (List<Credit>) getHibernateTemplate().find(
                "from Credit where user.id = ?", userId);
        return credits.isEmpty() ? null : credits.get(0);
    }

    @Override
    public List<Credit> getAllCredits() {
        return (List<Credit>) getHibernateTemplate().find("from Credit");
    }

    @Override
    public void saveCreditRecord(CreditRecord creditRecord) {
        getHibernateTemplate().save(creditRecord);
    }

    @Override
    public void updateCreditRecord(CreditRecord creditRecord) {
        getHibernateTemplate().update(creditRecord);
    }

    @Override
    public CreditRecord getCreditRecordById(Integer id) {
        return getHibernateTemplate().get(CreditRecord.class, id);
    }

    @Override
    public List<CreditRecord> getCreditRecordsByCreditId(Integer creditId) {
        return (List<CreditRecord>) getHibernateTemplate().find(
                "from CreditRecord where credit.id = ? order by recordTime desc", creditId);
    }

    @Override
    public List<CreditRecord> getCreditRecordsByUserId(Integer userId) {
        return (List<CreditRecord>) getHibernateTemplate().find(
                "select cr from CreditRecord cr join cr.credit c where c.user.id = ? order by cr.recordTime desc", userId);
    }
}
