package com.xianyu.service.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.xianyu.dao.CreditDao;
import com.xianyu.orm.Credit;
import com.xianyu.orm.CreditRecord;

/**
 * 信用Service实现类
 * @author 
 *
 */
@Service
@Transactional
public class CreditServiceImpl implements com.xianyu.service.CreditService {

    @Autowired
    private CreditDao creditDao;

    @Override
    public void createCredit(Credit credit) {
        credit.setCreditScore(100); // 初始信用分100
        credit.setCreditLevel(calculateCreditLevel(100));
        credit.setTransactionCount(0);
        credit.setPositiveRatingCount(0);
        credit.setNegativeRatingCount(0);
        credit.setPositiveRatingRate(0);
        credit.setLastUpdateTime(new Date());
        creditDao.saveCredit(credit);
    }

    @Override
    public void updateCredit(Credit credit) {
        credit.setLastUpdateTime(new Date());
        credit.setCreditLevel(calculateCreditLevel(credit.getCreditScore()));
        credit.setPositiveRatingRate(credit.getTransactionCount() > 0 ? 
                (float) credit.getPositiveRatingCount() / credit.getTransactionCount() : 0);
        creditDao.updateCredit(credit);
    }

    @Override
    public Credit getCreditById(Integer id) {
        return creditDao.getCreditById(id);
    }

    @Override
    public Credit getCreditByUserId(Integer userId) {
        return creditDao.getCreditByUserId(userId);
    }

    @Override
    public List<Credit> getAllCredits() {
        return creditDao.getAllCredits();
    }

    @Override
    public int calculateCreditScore(Integer userId) {
        Credit credit = creditDao.getCreditByUserId(userId);
        if (credit == null) {
            return 100; // 初始信用分100
        }

        // 信用分计算规则：
        // 初始分：100
        // 每完成一笔交易：+5
        // 每获得一个好评：+10
        // 每获得一个差评：-20
        int creditScore = 100;
        creditScore += credit.getTransactionCount() * 5;
        creditScore += credit.getPositiveRatingCount() * 10;
        creditScore += credit.getNegativeRatingCount() * (-20);

        // 信用分最低为0，最高为1000
        creditScore = Math.max(0, Math.min(1000, creditScore));
        return creditScore;
    }

    @Override
    public String calculateCreditLevel(int creditScore) {
        if (creditScore >= 800) {
            return "优秀";
        } else if (creditScore >= 600) {
            return "良好";
        } else if (creditScore >= 400) {
            return "一般";
        } else if (creditScore >= 200) {
            return "较差";
        } else {
            return "极差";
        }
    }

    @Override
    public void updateCreditScore(Integer userId, int changeScore, String reason, String relatedTransactionId) {
        Credit credit = creditDao.getCreditByUserId(userId);
        if (credit == null) {
            credit = new Credit();
            credit.setUser(new com.xianyu.orm.User());
            credit.getUser().setId(userId);
            credit.setCreditScore(100 + changeScore);
            credit.setTransactionCount(0);
            credit.setPositiveRatingCount(0);
            credit.setNegativeRatingCount(0);
            credit.setPositiveRatingRate(0);
            credit.setLastUpdateTime(new Date());
            credit.setCreditLevel(calculateCreditLevel(credit.getCreditScore()));
            creditDao.saveCredit(credit);
        } else {
            credit.setCreditScore(credit.getCreditScore() + changeScore);
            // 信用分最低为0，最高为1000
            credit.setCreditScore(Math.max(0, Math.min(1000, credit.getCreditScore())));
            credit.setLastUpdateTime(new Date());
            credit.setCreditLevel(calculateCreditLevel(credit.getCreditScore()));
            creditDao.updateCredit(credit);
        }

        // 保存信用记录
        CreditRecord creditRecord = new CreditRecord();
        creditRecord.setCredit(credit);
        creditRecord.setChangeScore(changeScore);
        creditRecord.setReason(reason);
        creditRecord.setRecordTime(new Date());
        creditRecord.setRelatedTransactionId(relatedTransactionId);
        creditDao.saveCreditRecord(creditRecord);
    }

    @Override
    public void saveCreditRecord(CreditRecord creditRecord) {
        creditRecord.setRecordTime(new Date());
        creditDao.saveCreditRecord(creditRecord);
    }

    @Override
    public void updateCreditRecord(CreditRecord creditRecord) {
        creditDao.updateCreditRecord(creditRecord);
    }

    @Override
    public CreditRecord getCreditRecordById(Integer id) {
        return creditDao.getCreditRecordById(id);
    }

    @Override
    public List<CreditRecord> getCreditRecordsByCreditId(Integer creditId) {
        return creditDao.getCreditRecordsByCreditId(creditId);
    }

    @Override
    public List<CreditRecord> getCreditRecordsByUserId(Integer userId) {
        return creditDao.getCreditRecordsByUserId(userId);
    }

    @Override
    public boolean checkCredit(Integer userId, int minimumCreditScore) {
        Credit credit = creditDao.getCreditByUserId(userId);
        if (credit == null) {
            return 100 >= minimumCreditScore; // 初始信用分100
        }
        return credit.getCreditScore() >= minimumCreditScore;
    }
}
