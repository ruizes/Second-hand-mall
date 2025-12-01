package com.xianyu.action;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Controller;

import com.opensymphony.xwork2.ActionSupport;
import com.xianyu.orm.Credit;
import com.xianyu.orm.CreditRecord;
import com.xianyu.service.CreditService;

/**
 * 信用Action类
 * @author 
 *
 */
@Controller
@Scope("prototype")
public class CreditAction extends ActionSupport {

    private static final long serialVersionUID = 1L;

    @Autowired
    private CreditService creditService;

    private Credit credit;
    private List<Credit> creditList;
    private List<CreditRecord> creditRecordList;
    private Integer creditId;
    private Integer userId;
    private int changeScore;
    private String reason;
    private String relatedTransactionId;
    private String message;

    // 获取用户信用信息
    public String getUserCredit() {
        try {
            // 假设当前登录用户ID为1，实际应用中应该从session中获取
            userId = 1;
            credit = creditService.getCreditByUserId(userId);
            if (credit == null) {
                message = "用户信用信息不存在";
            }
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            message = "获取用户信用信息失败";
            return ERROR;
        }
    }

    // 更新用户信用分
    public String updateCreditScore() {
        try {
            // 假设当前登录用户ID为1，实际应用中应该从session中获取
            userId = 1;
            creditService.updateCreditScore(userId, changeScore, reason, relatedTransactionId);
            message = "信用分更新成功";
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            message = "信用分更新失败";
            return ERROR;
        }
    }

    // 获取用户信用记录
    public String getUserCreditRecords() {
        try {
            // 假设当前登录用户ID为1，实际应用中应该从session中获取
            userId = 1;
            creditRecordList = creditService.getCreditRecordsByUserId(userId);
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            message = "获取用户信用记录失败";
            return ERROR;
        }
    }

    // 获取所有用户信用信息
    public String getAllCredits() {
        try {
            creditList = creditService.getAllCredits();
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            return ERROR;
        }
    }

    // 检查用户信用
    public String checkCredit() {
        try {
            // 假设当前登录用户ID为1，实际应用中应该从session中获取
            userId = 1;
            int minimumCreditScore = 600; // 最低信用分要求
            boolean result = creditService.checkCredit(userId, minimumCreditScore);
            if (result) {
                message = "用户信用符合要求";
            } else {
                message = "用户信用不符合要求";
            }
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            message = "检查用户信用失败";
            return ERROR;
        }
    }

    // Getters and Setters
    public Credit getCredit() {
        return credit;
    }

    public void setCredit(Credit credit) {
        this.credit = credit;
    }

    public List<Credit> getCreditList() {
        return creditList;
    }

    public void setCreditList(List<Credit> creditList) {
        this.creditList = creditList;
    }

    public List<CreditRecord> getCreditRecordList() {
        return creditRecordList;
    }

    public void setCreditRecordList(List<CreditRecord> creditRecordList) {
        this.creditRecordList = creditRecordList;
    }

    public Integer getCreditId() {
        return creditId;
    }

    public void setCreditId(Integer creditId) {
        this.creditId = creditId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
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

    public String getRelatedTransactionId() {
        return relatedTransactionId;
    }

    public void setRelatedTransactionId(String relatedTransactionId) {
        this.relatedTransactionId = relatedTransactionId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
