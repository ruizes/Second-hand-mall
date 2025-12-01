<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>检查信用</title>
<link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>检查信用</h1>
        <form action="${pageContext.request.contextPath}/Member/credit_checkCredit.action" method="post">
            <div class="form-group">
                <label for="requiredScore">所需信用分:</label>
                <input type="number" id="requiredScore" name="requiredScore" required>
            </div>
            <button type="submit" class="btn btn-primary">检查信用</button>
        </form>
        
        <s:if test="creditCheckResult != null">
            <h3>检查结果</h3>
            <s:if test="creditCheckResult">
                <p style="color: green;">信用分符合要求</p>
            </s:if>
            <s:else>
                <p style="color: red;">信用分不符合要求</p>
            </s:else>
        </s:if>
        
        <a href="${pageContext.request.contextPath}/Member/user_index.action" class="btn btn-default">返回首页</a>
    </div>
</body>
</html>
