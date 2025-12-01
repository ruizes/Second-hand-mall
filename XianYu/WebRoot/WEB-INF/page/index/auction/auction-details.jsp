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
    <title>拍卖详情</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pintuer.css" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/web.css" />
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/js/font-awesome-4.5.0/css/font-awesome.min.css" />
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery.js"></script>
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/pintuer.js"></script>
    <style>
        .auction-info {
            border: 1px solid #eee;
            padding: 15px;
            margin-bottom: 15px;
            border-radius: 5px;
        }
        .auction-price {
            color: #e74c3c;
            font-size: 24px;
            font-weight: bold;
        }
        .auction-time {
            color: #999;
            font-size: 16px;
            margin-top: 10px;
        }
        .auction-status {
            padding: 5px 10px;
            border-radius: 3px;
            font-size: 14px;
            margin-top: 10px;
            display: inline-block;
        }
        .status-running {
            background-color: #5cb85c;
            color: white;
        }
        .status-ended {
            background-color: #999;
            color: white;
        }
        .bid-form {
            border: 1px solid #eee;
            padding: 15px;
            border-radius: 5px;
            background-color: #f9f9f9;
        }
        .bid-history {
            border: 1px solid #eee;
            padding: 15px;
            margin-top: 15px;
            border-radius: 5px;
        }
        .bid-item {
            border-bottom: 1px solid #eee;
            padding: 10px 0;
        }
        .bid-item:last-child {
            border-bottom: none;
        }
        .bid-price {
            color: #e74c3c;
            font-weight: bold;
        }
        .bid-time {
            color: #999;
            font-size: 12px;
        }
    </style>
</head>
<body>
    <%@include file="../../common/top.jspf"%>
    
    <div class="container">
        <div class="line">
            <div class="x12">
                <h2>${auction.commodity.name}</h2>
                <hr />
            </div>
        </div>
        
        <div class="line">
            <div class="x7">
                <div class="banner" data-pointer="0">
                    <div class="carousel">
                        <div class="item">
                            <img src="${pageContext.request.contextPath}/uploadImg/${auction.commodity.imgUrl}" height="350px" width="320px" />
                        </div>
                        <div class="item">
                            <img src="${pageContext.request.contextPath}/uploadImg/${auction.commodity.canshuUrl}" height="350px" width="320px" />
                        </div>
                    </div>
                </div>
                
                <div class="tab">
                    <div class="tab-head">
                        <strong>商品详情</strong>
                        <ul class="tab-nav">
                            <li class="active"><a href="#tab-start">宝贝介绍</a></li>
                            <li><a href="#tab-norm">参数规格</a></li>
                        </ul>
                    </div>
                    <div class="tab-body">
                        <div class="tab-panel active" id="tab-start">
                            <p class="strong-title">宝贝介绍</p>
                            <div class="line">
                                <div class="x12">
                                    <strong>${auction.commodity.miaoshu}</strong>
                                </div>
                            </div>
                        </div>
                        <div class="tab-panel" id="tab-norm">
                            <div class="line">
                                <div class="x8">
                                    <img src="${pageContext.request.contextPath}/uploadImg/${auction.commodity.canshuUrl}" />
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
            
            <div class="x5">
                <div class="auction-info">
                    <div class="line">
                        <div class="x12">
                            <span class="auction-price">当前价：¥${auction.currentPrice}</span>
                        </div>
                    </div>
                    <div class="line">
                        <div class="x12">
                            <span class="auction-time">起拍价：¥${auction.startPrice}</span>
                        </div>
                    </div>
                    <div class="line">
                        <div class="x12">
                            <span class="auction-time">结束时间：${auction.endTime}</span>
                        </div>
                    </div>
                    <div class="line">
                        <div class="x12">
                            <span class="auction-status ${auction.status == 'running' ? 'status-running' : 'status-ended'}">
                                ${auction.status == 'running' ? '正在拍卖' : '已结束'}
                            </span>
                        </div>
                    </div>
                    
                    <s:if test="auction.status == 'running'">
                        <div class="bid-form">
                            <h4>出价</h4>
                            <s:form action="auction-bid" method="post">
                                <s:hidden name="auction.id" value="%{auction.id}" />
                                <div class="line">
                                    <div class="x8">
                                        <s:textfield name="bidPrice" placeholder="请输入出价金额" class="input" />
                                    </div>
                                    <div class="x4">
                                        <s:submit value="立即出价" class="button bg-yellow" />
                                    </div>
                                </div>
                            </s:form>
                        </div>
                    </s:if>
                    
                    <s:if test="auction.status == 'ended' && auction.winner != null">
                        <div class="line">
                            <div class="x12">
                                <h4>拍卖结果</h4>
                                <p>获胜者：${auction.winner.username}</p>
                                <p>最终价格：¥${auction.currentPrice}</p>
                            </div>
                        </div>
                    </s:if>
                </div>
                
                <div class="bid-history">
                    <h4>出价历史</h4>
                    <s:iterator value="auction.bids" var="bid">
                        <div class="bid-item">
                            <div class="line">
                                <div class="x6">
                                    <span>${bid.user.username}</span>
                                </div>
                                <div class="x6">
                                    <span class="bid-price">¥${bid.bidPrice}</span>
                                </div>
                            </div>
                            <div class="line">
                                <div class="x12">
                                    <span class="bid-time">${bid.bidTime}</span>
                                </div>
                            </div>
                        </div>
                    </s:iterator>
                </div>
            </div>
        </div>
    </div>
    
    <%@include file="../../common/footer.jspf"%>
</body>
</html>