<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Selected Condiments</title>
</head>
<body>
<h2>Your Sandwich Condiments:</h2>

<c:choose>
    <c:when test="${not empty selectedCondiments}">
        <ul>
            <c:forEach var="item" items="${selectedCondiments}">
                <li><strong>${item}</strong></li>
            </c:forEach>
        </ul>
    </c:when>
    <c:otherwise>
        <p style="color: red;">You didn't choose any condiments!</p>
    </c:otherwise>
</c:choose>

<br>
<a href="${pageContext.request.contextPath}/">Back to menu</a>
</body>
</html>