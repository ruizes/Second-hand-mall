package com.xianyu.orm;

import java.util.Date;

/**
 * 信用记录表
 * @author 
 *
 */
public class CreditRecord implements java.io.Serializable {
    private Integer id;
    private Credit credit; // 关联的信用信息
    private int changeScore; // 信用分变化值（正数为增加，负数为减少）
    private String reason; // 信用分变化原因（如：交易成功、好评、差评、违规等）
    private Date recordTime; // 记录时间
    private String relatedTransactionId; // 相关交易ID（如果信用分变化与交易相关）

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Credit getCredit() {
        return credit;
    }

    public void setCredit(Credit credit) {
        this.credit = credit;
    }

    public int getChangeScore() {
        return changeScore;
    }

    public void setChangeScore(int changeScore) {
        this.changeScore = changeScore;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Date getRecordTime() {
        return recordTime;
    }

    public void setRecordTime(Date recordTime) {
        this.recordTime = recordTime;
    }

    public String getRelatedTransactionId() {
        return relatedTransactionId;
    }

    public void setRelatedTransactionId(String relatedTransactionId) {
        this.relatedTransactionId = relatedTransactionId;
    }
}
