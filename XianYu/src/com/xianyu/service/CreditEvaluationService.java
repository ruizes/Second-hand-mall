package com.xianyu.service;

import com.xianyu.orm.CreditEvaluation;
import java.util.List;

public interface CreditEvaluationService {
    // 保存信用评价
    void save(CreditEvaluation evaluation);
    
    // 更新信用评价
    void update(CreditEvaluation evaluation);
    
    // 删除信用评价
    void delete(Long id);
    
    // 根据ID查询信用评价
    CreditEvaluation findById(Long id);
    
    // 根据被评价人ID查询信用评价
    List<CreditEvaluation> findByEvaluatee(Long evaluateeId);
    
    // 根据评价人ID查询信用评价
    List<CreditEvaluation> findByEvaluator(Long evaluatorId);
    
    // 根据订单ID查询信用评价
    CreditEvaluation findByOrder(Long orderId);
    
    // 计算用户信用分
    void calculateCreditScore(Long userId);
}
