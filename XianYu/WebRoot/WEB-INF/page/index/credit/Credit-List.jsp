<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>所有用户信用信息</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>所有用户信用信息</h1>
        <table class="table table-striped">
            <thead>
                <tr>
                    <th>用户ID</th>
                    <th>用户名</th>
                    <th>信用分</th>
                    <th>信用等级</th>
                    <th>交易次数</th>
                    <th>好评次数</th>
                    <th>差评次数</th>
                    <th>好评率</th>
                    <th>最后更新时间</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody>
                <s:iterator value="creditList" var="credit">
                    <tr>
                        <td>${credit.user.id}</td>
                        <td>${credit.user.username}</td>
                        <td>${credit.creditScore}</td>
                        <td>${credit.creditLevel}</td>
                        <td>${credit.transactionCount}</td>
                        <td>${credit.positiveRatingCount}</td>
                        <td>${credit.negativeRatingCount}</td>
                        <td>${credit.positiveRatingRate}%</td>
                        <td><fmt:formatDate value="${credit.lastUpdateTime}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
                        <td>
                            <a href="${pageContext.request.contextPath}/Member/credit_getUserCredit.action?userId=${credit.user.id}" class="btn btn-sm btn-primary">查看详情</a>
                        </td>
                    </tr>
                </s:iterator>
            </tbody>
        </table>
        <a href="${pageContext.request.contextPath}/Member/user_index.action" class="btn btn-default">返回首页</a>
    </div>
</body>
</html>
