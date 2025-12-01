<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>拍卖详情</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>拍卖详情</h1>
        <s:if test="auction != null">
            <div class="auction-detail">
                <h2>${auction.commodity.name}</h2>
                <p>${auction.commodity.description}</p>
                <img src="${pageContext.request.contextPath}/images/${auction.commodity.image}" alt="${auction.commodity.name}" style="max-width: 300px; max-height: 300px;">
                <table class="table">
                    <tr>
                        <td>起拍价:</td>
                        <td>¥${auction.startingPrice}</td>
                    </tr>
                    <tr>
                        <td>保留价:</td>
                        <td>¥${auction.reservePrice}</td>
                    </tr>
                    <tr>
                        <td>开始时间:</td>
                        <td><fmt:formatDate value="${auction.startTime}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
                    </tr>
                    <tr>
                        <td>结束时间:</td>
                        <td><fmt:formatDate value="${auction.endTime}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
                    </tr>
                    <tr>
                        <td>当前最高价:</td>
                        <td>
                            <s:if test="auction.highestBid != null">
                                ¥${auction.highestBid.bidPrice} (出价人: ${auction.highestBid.bidder.username})
                            </s:if>
                            <s:else>
                                暂无出价
                            </s:else>
                        </td>
                    </tr>
                    <tr>
                        <td>状态:</td>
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
                    </tr>
                </table>
                
                <!-- 出价表单 -->
                <s:if test="auction.active">
                    <h3>出价</h3>
                    <form action="${pageContext.request.contextPath}/Member/auction_placeBid.action" method="post">
                        <input type="hidden" name="auctionId" value="${auction.id}">
                        <div class="form-group">
                            <label for="bidPrice">出价金额 (¥):</label>
                            <input type="number" id="bidPrice" name="bidPrice" step="0.01" min="${auction.startingPrice}" required>
                        </div>
                        <button type="submit" class="btn btn-primary">出价</button>
                    </form>
                    
                    <!-- 自动出价设置 -->
                    <h3>自动出价设置</h3>
                    <form action="${pageContext.request.contextPath}/Member/auction_setAutoBid.action" method="post">
                        <input type="hidden" name="auctionId" value="${auction.id}">
                        <div class="form-group">
                            <label for="maxBidPrice">最高出价金额 (¥):</label>
                            <input type="number" id="maxBidPrice" name="maxBidPrice" step="0.01" min="${auction.startingPrice}" required>
                        </div>
                        <button type="submit" class="btn btn-primary">设置自动出价</button>
                    </form>
                </s:if>
                
                <!-- 拍卖结果 -->
                <s:if test="auction.completed">
                    <h3>拍卖结果</h3>
                    <s:if test="auction.highestBid != null && auction.highestBid.bidPrice >= auction.reservePrice">
                        <p>拍卖成功! 买受人: ${auction.highestBid.bidder.username}, 成交价: ¥${auction.highestBid.bidPrice}</p>
                    </s:if>
                    <s:else>
                        <p>流拍</p>
                    </s:else>
                </s:if>
                
                <!-- 出价记录 -->
                <h3>出价记录</h3>
                <table class="table table-striped">
                    <thead>
                        <tr>
                            <th>出价时间</th>
                            <th>出价人</th>
                            <th>出价金额</th>
                            <th>是否自动出价</th>
                        </tr>
                    </thead>
                    <tbody>
                        <s:iterator value="auction.bids" var="bid">
                            <tr>
                                <td><fmt:formatDate value="${bid.bidTime}" pattern="yyyy-MM-dd HH:mm:ss" /></td>
                                <td>${bid.bidder.username}</td>
                                <td>¥${bid.bidPrice}</td>
                                <td>
                                    <s:if test="bid.autoBid">
                                        是
                                    </s:if>
                                    <s:else>
                                        否
                                    </s:else>
                                </td>
                            </tr>
                        </s:iterator>
                    </tbody>
                </table>
            </div>
        </s:if>
        <s:else>
            <p>拍卖不存在</p>
        </s:else>
        <a href="${pageContext.request.contextPath}/Member/auction_getAllAuctions.action" class="btn btn-primary">返回拍卖列表</a>
        <a href="${pageContext.request.contextPath}/Member/user_index.action" class="btn btn-default">返回首页</a>
    </div>
</body>
</html>
