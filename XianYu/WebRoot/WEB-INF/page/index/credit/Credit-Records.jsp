<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>信用记录</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>信用记录</h1>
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
                <s:iterator value="creditRecords" var="record">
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
        <a href="${pageContext.request.contextPath}/Member/credit_getUserCredit.action" class="btn btn-primary">查看我的信用</a>
        <a href="${pageContext.request.contextPath}/Member/user_index.action" class="btn btn-default">返回首页</a>
    </div>
</body>
</html>
