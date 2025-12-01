package com.xianyu.service;

import java.util.List;

import com.xianyu.orm.Credit;
import com.xianyu.orm.CreditRecord;

/**
 * 信用Service接口
 * @author 
 *
 */
public interface CreditService {
    /**
     * 创建信用信息
     * @param credit 信用信息
     */
    void createCredit(Credit credit);

    /**
     * 更新信用信息
     * @param credit 信用信息
     */
    void updateCredit(Credit credit);

    /**
     * 根据ID获取信用信息
     * @param id 信用ID
     * @return 信用信息
     */
    Credit getCreditById(Integer id);

    /**
     * 根据用户ID获取信用信息
     * @param userId 用户ID
     * @return 信用信息
     */
    Credit getCreditByUserId(Integer userId);

    /**
     * 获取所有信用信息
     * @return 信用信息列表
     */
    List<Credit> getAllCredits();

    /**
     * 计算信用分
     * @param userId 用户ID
     * @return 信用分
     */
    int calculateCreditScore(Integer userId);

    /**
     * 计算信用等级
     * @param creditScore 信用分
     * @return 信用等级
     */
    String calculateCreditLevel(int creditScore);

    /**
     * 更新用户信用分
     * @param userId 用户ID
     * @param changeScore 信用分变化值
     * @param reason 变化原因
     * @param relatedTransactionId 相关交易ID
     */
    void updateCreditScore(Integer userId, int changeScore, String reason, String relatedTransactionId);

    /**
     * 保存信用记录
     * @param creditRecord 信用记录
     */
    void saveCreditRecord(CreditRecord creditRecord);

    /**
     * 更新信用记录
     * @param creditRecord 信用记录
     */
    void updateCreditRecord(CreditRecord creditRecord);

    /**
     * 根据ID获取信用记录
     * @param id 信用记录ID
     * @return 信用记录
     */
    CreditRecord getCreditRecordById(Integer id);

    /**
     * 根据信用ID获取所有信用记录
     * @param creditId 信用ID
     * @return 信用记录列表
     */
    List<CreditRecord> getCreditRecordsByCreditId(Integer creditId);

    /**
     * 根据用户ID获取所有信用记录
     * @param userId 用户ID
     * @return 信用记录列表
     */
    List<CreditRecord> getCreditRecordsByUserId(Integer userId);

    /**
     * 检查用户信用是否符合要求
     * @param userId 用户ID
     * @param minimumCreditScore 最低信用分要求
     * @return 是否符合要求
     */
    boolean checkCredit(Integer userId, int minimumCreditScore);
}
