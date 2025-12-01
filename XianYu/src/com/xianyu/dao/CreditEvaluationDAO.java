package com.xianyu.dao;

import com.xianyu.orm.CreditEvaluation;
import java.util.List;

public interface CreditEvaluationDAO extends BaseDao<CreditEvaluation> {
    // 根据被评价人ID查询信用评价
    List<CreditEvaluation> findByEvaluatee(Long evaluateeId);
    
    // 根据评价人ID查询信用评价
    List<CreditEvaluation> findByEvaluator(Long evaluatorId);
    
    // 根据订单ID查询信用评价
    CreditEvaluation findByOrder(Long orderId);
}
