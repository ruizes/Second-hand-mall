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
    <title>拍卖列表</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/pintuer.css" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/web.css" />
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/js/font-awesome-4.5.0/css/font-awesome.min.css" />
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery.js"></script>
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/pintuer.js"></script>
    <style>
        .auction-item {
            border: 1px solid #eee;
            padding: 15px;
            margin-bottom: 15px;
            border-radius: 5px;
            transition: all 0.3s ease;
        }
        .auction-item:hover {
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        .auction-price {
            color: #e74c3c;
            font-size: 18px;
            font-weight: bold;
        }
        .auction-time {
            color: #999;
            font-size: 14px;
        }
        .auction-status {
            padding: 3px 8px;
            border-radius: 3px;
            font-size: 12px;
        }
        .status-running {
            background-color: #5cb85c;
            color: white;
        }
        .status-ended {
            background-color: #999;
            color: white;
        }
    </style>
</head>
<body>
    <%@include file="../../common/top.jspf"%>
    
    <div class="container">
        <div class="line">
            <div class="x12">
                <h2>正在拍卖的商品</h2>
                <hr />
            </div>
        </div>
        
        <div class="line">
            <s:iterator value="auctions" var="auction">
                <div class="x4">
                    <div class="auction-item">
                        <div class="line">
                            <div class="x12">
                                <img src="${pageContext.request.contextPath}/uploadImg/${auction.commodity.imgUrl}" height="200px" width="100%" style="object-fit: cover;" />
                            </div>
                        </div>
                        <div class="line">
                            <div class="x12">
                                <h4>${auction.commodity.name}</h4>
                            </div>
                        </div>
                        <div class="line">
                            <div class="x6">
                                <span class="auction-price">起拍价：¥${auction.startPrice}</span>
                            </div>
                            <div class="x6">
                                <span class="auction-price">当前价：¥${auction.currentPrice}</span>
                            </div>
                        </div>
                        <div class="line">
                            <div class="x6">
                                <span class="auction-time">结束时间：${auction.endTime}</span>
                            </div>
                            <div class="x6">
                                <span class="auction-status ${auction.status == 'running' ? 'status-running' : 'status-ended'}">
                                    ${auction.status == 'running' ? '正在拍卖' : '已结束'}
                                </span>
                            </div>
                        </div>
                        <div class="line">
                            <div class="x12">
                                <a href="auction-details.action?id=${auction.id}" class="button button-small bg-blue">查看详情</a>
                            </div>
                        </div>
                    </div>
                </div>
            </s:iterator>
        </div>
    </div>
    
    <%@include file="../../common/footer.jspf"%>
</body>
</html>