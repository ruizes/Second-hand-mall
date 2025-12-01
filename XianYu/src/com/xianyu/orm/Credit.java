package com.xianyu.orm;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * 信用表
 * @author 
 *
 */
public class Credit implements java.io.Serializable {
    private Integer id;
    private User user; // 关联的用户
    private int creditScore; // 信用分
    private String creditLevel; // 信用等级（如：优秀、良好、一般、较差）
    private int transactionCount; // 交易次数
    private int positiveRatingCount; // 好评次数
    private int negativeRatingCount; // 差评次数
    private float positiveRatingRate; // 好评率
    private Date lastUpdateTime; // 最后更新时间
    private Set<CreditRecord> creditRecords = new HashSet<CreditRecord>(); // 信用记录

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getCreditScore() {
        return creditScore;
    }

    public void setCreditScore(int creditScore) {
        this.creditScore = creditScore;
    }

    public String getCreditLevel() {
        return creditLevel;
    }

    public void setCreditLevel(String creditLevel) {
        this.creditLevel = creditLevel;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public void setTransactionCount(int transactionCount) {
        this.transactionCount = transactionCount;
    }

    public int getPositiveRatingCount() {
        return positiveRatingCount;
    }

    public void setPositiveRatingCount(int positiveRatingCount) {
        this.positiveRatingCount = positiveRatingCount;
    }

    public int getNegativeRatingCount() {
        return negativeRatingCount;
    }

    public void setNegativeRatingCount(int negativeRatingCount) {
        this.negativeRatingCount = negativeRatingCount;
    }

    public float getPositiveRatingRate() {
        return positiveRatingRate;
    }

    public void setPositiveRatingRate(float positiveRatingRate) {
        this.positiveRatingRate = positiveRatingRate;
    }

    public Date getLastUpdateTime() {
        return lastUpdateTime;
    }

    public void setLastUpdateTime(Date lastUpdateTime) {
        this.lastUpdateTime = lastUpdateTime;
    }

    public Set<CreditRecord> getCreditRecords() {
        return creditRecords;
    }

    public void setCreditRecords(Set<CreditRecord> creditRecords) {
        this.creditRecords = creditRecords;
    }
}
