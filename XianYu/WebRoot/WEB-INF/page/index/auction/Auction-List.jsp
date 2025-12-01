<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>所有拍卖</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>所有拍卖</h1>
        <a href="${pageContext.request.contextPath}/Member/auction_getActiveAuctions.action" class="btn btn-primary">正在进行的拍卖</a>
        <a href="${pageContext.request.contextPath}/Member/auction_getCompletedAuctions.action" class="btn btn-default">已完成的拍卖</a>
        <table class="table table-striped">
            <thead>
                <tr>
                    <th>拍卖ID</th>
                    <th>商品名称</th>
                    <th>起拍价</th>
                    <th>保留价</th>
                    <th>开始时间</th>
                    <th>结束时间</th>
                    <th>状态</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody>
                <s:iterator value="auctionList" var="auction">
                    <tr>
                        <td>${auction.id}</td>
                        <td>${auction.commodity.name}</td>
                        <td>¥${auction.startingPrice}</td>
                        <td>¥${auction.reservePrice}</td>
                        <td><fmt:formatDate value="${auction.startTime}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
                        <td><fmt:formatDate value="${auction.endTime}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
                        <td>
                            <s:if test="auction.active">
                                正在进行
                            </s:if>
                            <s:elseif test="auction.completed">
                                已完成
                            </s:elseif>
                            <s:else>
                                未开始
                            </s:else>
                        </td>
                        <td>
                            <a href="${pageContext.request.contextPath}/Member/auction_getAuctionDetail.action?auctionId=${auction.id}" class="btn btn-sm btn-primary">查看详情</a>
                        </td>
                    </tr>
                </s:iterator>
            </tbody>
        </table>
        <a href="${pageContext.request.contextPath}/Member/user_index.action" class="btn btn-default">返回首页</a>
    </div>
</body>
</html>
