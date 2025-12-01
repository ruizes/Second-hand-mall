<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>用户信用信息</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>用户信用信息</h1>
        <s:if test="credit != null">
            <div class="credit-info">
                <h2>${credit.user.username} 的信用信息</h2>
                <table class="table">
                    <tr>
                        <td>信用分:</td>
                        <td>${credit.creditScore}</td>
                    </tr>
                    <tr>
                        <td>信用等级:</td>
                        <td>${credit.creditLevel}</td>
                    </tr>
                    <tr>
                        <td>交易次数:</td>
                        <td>${credit.transactionCount}</td>
                    </tr>
                    <tr>
                        <td>好评次数:</td>
                        <td>${credit.positiveRatingCount}</td>
                    </tr>
                    <tr>
                        <td>差评次数:</td>
                        <td>${credit.negativeRatingCount}</td>
                    </tr>
                    <tr>
                        <td>好评率:</td>
                        <td>${credit.positiveRatingRate}%</td>
                    </tr>
                    <tr>
                        <td>最后更新时间:</td>
                        <td><fmt:formatDate value="${credit.lastUpdateTime}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
                    </tr>
                </table>
                
                <!-- 信用记录 -->
                <h3>信用记录</h3>
                <table class="table table-striped">
                    <thead>
                        <tr>
                            <th>记录时间</th>
                            <th>信用分变化</th>
                            <th>原因</th>
                            <th>相关交易ID</th>
                        </tr>
                    </thead>
                    <tbody>
                        <s:iterator value="credit.creditRecords" var="record">
                            <tr>
                                <td><fmt:formatDate value="${record.recordTime}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
                                <td>
                                    <s:if test="record.changeScore > 0">
                                        +${record.changeScore}
                                    </s:if>
                                    <s:else>
                                        ${record.changeScore}
                                    </s:else>
                                </td>
                                <td>${record.reason}</td>
                                <td>${record.relatedTransactionId}</td>
                            </tr>
                        </s:iterator>
                    </tbody>
                </table>
            </div>
        </s:if>
        <s:else>
            <p>用户信用信息不存在</p>
        </s:else>
        <a href="${pageContext.request.contextPath}/Member/user_index.action" class="btn btn-default">返回首页</a>
    </div>
</body>
</html>
