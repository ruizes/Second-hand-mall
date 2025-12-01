package com.xianyu.dao;

import java.util.List;

import com.xianyu.orm.Credit;
import com.xianyu.orm.CreditRecord;

/**
 * 信用DAO接口
 * @author 
 *
 */
public interface CreditDao {
    /**
     * 保存信用信息
     * @param credit 信用信息
     */
    void saveCredit(Credit credit);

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
}
