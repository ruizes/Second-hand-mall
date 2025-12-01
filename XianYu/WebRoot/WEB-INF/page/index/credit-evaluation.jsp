<%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%
    String path = request.getContextPath();
    String basePath = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + path + "/";
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8" />
    <title>信用评价</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pintuer.css" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/web.css" />
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/js/font-awesome-4.5.0/css/font-awesome.min.css" />
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery.js"></script>
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/pintuer.js"></script>
    <style>
        .credit-info {
            border: 1px solid #eee;
            padding: 15px;
            margin-bottom: 15px;
            border-radius: 5px;
            background-color: #f9f9f9;
        }
        .credit-score {
            font-size: 36px;
            font-weight: bold;
            color: #f39c12;
        }
        .credit-level {
            font-size: 24px;
            color: #3498db;
            margin-top: 10px;
        }
        .evaluation-item {
            border: 1px solid #eee;
            padding: 15px;
            margin-bottom: 15px;
            border-radius: 5px;
        }
        .evaluation-score {
            color: #f39c12;
            font-weight: bold;
        }
        .evaluation-comment {
            margin-top: 10px;
            color: #666;
        }
        .evaluation-time {
            color: #999;
            font-size: 12px;
            margin-top: 10px;
        }
    </style>
</head>
<body>
    <%@include file="../common/top.jspf"%>
    
    <div class="container">
        <div class="line">
            <div class="x12">
                <h2>信用评价</h2>
                <hr />
            </div>
        </div>
        
        <div class="line">
            <div class="x4">
                <div class="credit-info">
                    <h3>我的信用信息</h3>
                    <div class="line">
                        <div class="x12">
                            <span class="credit-score">${user.creditScore}</span>
                        </div>
                    </div>
                    <div class="line">
                        <div class="x12">
                            <span class="credit-level">${user.creditLevel}</span>
                        </div>
                    </div>
                    <div class="line">
                        <div class="x12">
                            <p>信用等级说明：</p>
                            <p>普通会员：100分及以上</p>
                            <p>良好会员：200分及以上</p>
                            <p>优秀会员：300分及以上</p>
                            <p>VIP会员：500分及以上</p>
                        </div>
                    </div>
                </div>
            </div>
            
            <div class="x8">
                <h3>评价记录</h3>
                <s:iterator value="creditEvaluations" var="evaluation">
                    <div class="evaluation-item">
                        <div class="line">
                            <div class="x6">
                                <span>评价人：${evaluation.evaluator.username}</span>
                            </div>
                            <div class="x6">
                                <span class="evaluation-score">评分：${evaluation.score}分</span>
                            </div>
                        </div>
                        <div class="line">
                            <div class="x12">
                                <span class="evaluation-comment">评价：${evaluation.comment}</span>
                            </div>
                        </div>
                        <div class="line">
                            <div class="x12">
                                <span class="evaluation-time">评价时间：${evaluation.evaluationTime}</span>
                            </div>
                        </div>
                    </div>
                </s:iterator>
            </div>
        </div>
    </div>
    
    <%@include file="../common/footer.jspf"%>
</body>
</html>