package com.xianyu.dao.impl;

import com.xianyu.dao.CreditEvaluationDAO;
import com.xianyu.orm.CreditEvaluation;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("creditEvaluationDAO")
public class CreditEvaluationDAOImpl extends BaseDaoImpl<CreditEvaluation> implements CreditEvaluationDAO {
    @Override
    public List<CreditEvaluation> findByEvaluatee(Long evaluateeId) {
        String hql = "from CreditEvaluation where evaluatee.id = ? order by evaluationTime desc";
        return getSession().createQuery(hql).setParameter(0, evaluateeId).list();
    }

    @Override
    public List<CreditEvaluation> findByEvaluator(Long evaluatorId) {
        String hql = "from CreditEvaluation where evaluator.id = ? order by evaluationTime desc";
        return getSession().createQuery(hql).setParameter(0, evaluatorId).list();
    }

    @Override
    public CreditEvaluation findByOrder(Long orderId) {
        String hql = "from CreditEvaluation where order.id = ?";
        List<CreditEvaluation> evaluations = getSession().createQuery(hql).setParameter(0, orderId).list();
        return evaluations.isEmpty() ? null : evaluations.get(0);
    }
}
