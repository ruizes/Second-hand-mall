package com.xianyu.service.impl;

import com.xianyu.dao.CreditEvaluationDAO;
import com.xianyu.dao.UserDAO;
import com.xianyu.orm.CreditEvaluation;
import com.xianyu.orm.User;
import com.xianyu.service.CreditEvaluationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service("creditEvaluationService")
@Transactional
public class CreditEvaluationServiceImpl implements CreditEvaluationService {
    @Resource(name = "creditEvaluationDAO")
    private CreditEvaluationDAO creditEvaluationDAO;
    
    @Resource(name = "userDAO")
    private UserDAO userDAO;

    @Override
    public void save(CreditEvaluation evaluation) {
        creditEvaluationDAO.save(evaluation);
        // 计算并更新被评价人的信用分
        calculateCreditScore(evaluation.getEvaluatee().getId());
    }

    @Override
    public void update(CreditEvaluation evaluation) {
        creditEvaluationDAO.update(evaluation);
        // 计算并更新被评价人的信用分
        calculateCreditScore(evaluation.getEvaluatee().getId());
    }

    @Override
    public void delete(Long id) {
        CreditEvaluation evaluation = creditEvaluationDAO.findById(id);
        if (evaluation != null) {
            creditEvaluationDAO.delete(id);
            // 计算并更新被评价人的信用分
            calculateCreditScore(evaluation.getEvaluatee().getId());
        }
    }

    @Override
    public CreditEvaluation findById(Long id) {
        return creditEvaluationDAO.findById(id);
    }

    @Override
    public List<CreditEvaluation> findByEvaluatee(Long evaluateeId) {
        return creditEvaluationDAO.findByEvaluatee(evaluateeId);
    }

    @Override
    public List<CreditEvaluation> findByEvaluator(Long evaluatorId) {
        return creditEvaluationDAO.findByEvaluator(evaluatorId);
    }

    @Override
    public CreditEvaluation findByOrder(Long orderId) {
        return creditEvaluationDAO.findByOrder(orderId);
    }

    @Override
    public void calculateCreditScore(Long userId) {
        User user = userDAO.findById(userId);
        if (user == null) {
            return;
        }
        
        List<CreditEvaluation> evaluations = creditEvaluationDAO.findByEvaluatee(userId);
        if (evaluations.isEmpty()) {
            user.setCreditScore(100); // 初始信用分
        } else {
            int totalScore = 0;
            for (CreditEvaluation evaluation : evaluations) {
                totalScore += evaluation.getScore();
            }
            int averageScore = totalScore / evaluations.size();
            user.setCreditScore(averageScore);
        }
        
        // 根据信用分设置信用等级
        if (user.getCreditScore() >= 500) {
            user.setCreditLevel("VIP会员");
        } else if (user.getCreditScore() >= 300) {
            user.setCreditLevel("优秀会员");
        } else if (user.getCreditScore() >= 200) {
            user.setCreditLevel("良好会员");
        } else {
            user.setCreditLevel("普通会员");
        }
        
        userDAO.update(user);
    }
}
