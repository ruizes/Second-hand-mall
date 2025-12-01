<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>已完成的拍卖</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>已完成的拍卖</h1>
        <a href="${pageContext.request.contextPath}/Member/auction_getAllAuctions.action" class="btn btn-primary">所有拍卖</a>
        <a href="${pageContext.request.contextPath}/Member/auction_getActiveAuctions.action" class="btn btn-default">正在进行的拍卖</a>
        <table class="table table-striped">
            <thead>
                <tr>
                    <th>拍卖ID</th>
                    <th>商品名称</th>
                    <th>起拍价</th>
                    <th>保留价</th>
                    <th>开始时间</th>
                    <th>结束时间</th>
                    <th>最终成交价</th>
                    <th>买受人</th>
                    <th>状态</th>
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
                            <s:if test="auction.highestBid != null">
                                ¥${auction.highestBid.bidPrice}
                            </s:if>
                            <s:else>
                                流拍
                            </s:else>
                        </td>
                        <td>
                            <s:if test="auction.highestBid != null">
                                ${auction.highestBid.bidder.username}
                            </s:if>
                            <s:else>
                                -</s:else>
                        </td>
                        <td>
                            <s:if test="auction.highestBid != null && auction.highestBid.bidPrice >= auction.reservePrice">
                                拍卖成功
                            </s:if>
                            <s:else>
                                流拍
                            </s:else>
                        </td>
                    </tr>
                </s:iterator>
            </tbody>
        </table>
        <a href="${pageContext.request.contextPath}/Member/user_index.action" class="btn btn-default">返回首页</a>
    </div>
</body>
</html>
