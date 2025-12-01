package com.xianyu.action;

import com.xianyu.orm.CreditEvaluation;
import com.xianyu.orm.User;
import com.xianyu.service.CreditEvaluationService;
import org.apache.struts2.ServletActionContext;
import org.springframework.stereotype.Controller;

import javax.annotation.Resource;
import java.util.List;

@Controller("creditEvaluationAction")
public class CreditEvaluationAction extends BaseAction {
    @Resource(name = "creditEvaluationService")
    private CreditEvaluationService creditEvaluationService;
    
    private CreditEvaluation creditEvaluation;
    private List<CreditEvaluation> creditEvaluations;
    private Long id;
    private Long orderId;
    private Long evaluateeId;
    private Integer score;
    private String comment;
    
    // 信用评价列表
    public String list() {
        User user = (User) ServletActionContext.getRequest().getSession().getAttribute("user");
        creditEvaluations = creditEvaluationService.findByEvaluatee(user.getId());
        return "list";
    }
    
    // 提交信用评价
    public String submit() {
        User evaluator = (User) ServletActionContext.getRequest().getSession().getAttribute("user");
        User evaluatee = new User();
        evaluatee.setId(evaluateeId);
        
        CreditEvaluation evaluation = new CreditEvaluation();
        evaluation.setEvaluator(evaluator);
        evaluation.setEvaluatee(evaluatee);
        evaluation.setScore(score);
        evaluation.setComment(comment);
        
        creditEvaluationService.save(evaluation);
        addActionMessage("评价提交成功");
        return "submit";
    }
    
    // getter和setter方法
    public CreditEvaluation getCreditEvaluation() {
        return creditEvaluation;
    }
    
    public void setCreditEvaluation(CreditEvaluation creditEvaluation) {
        this.creditEvaluation = creditEvaluation;
    }
    
    public List<CreditEvaluation> getCreditEvaluations() {
        return creditEvaluations;
    }
    
    public void setCreditEvaluations(List<CreditEvaluation> creditEvaluations) {
        this.creditEvaluations = creditEvaluations;
    }
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getOrderId() {
        return orderId;
    }
    
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }
    
    public Long getEvaluateeId() {
        return evaluateeId;
    }
    
    public void setEvaluateeId(Long evaluateeId) {
        this.evaluateeId = evaluateeId;
    }
    
    public Integer getScore() {
        return score;
    }
    
    public void setScore(Integer score) {
        this.score = score;
    }
    
    public String getComment() {
        return comment;
    }
    
    public void setComment(String comment) {
        this.comment = comment;
    }
}
