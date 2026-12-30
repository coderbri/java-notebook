<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Current Visit Count</title>
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Cormorant+Garamond:ital,wght@0,600;1,500&family=Courier+Prime&family=Libre+Baskerville&display=swap">
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
<main class="card">
    <svg class="frame" viewBox="0 0 640 300" preserveAspectRatio="none" aria-hidden="true">
        <path d="M18 2H622Q622 18 638 18V282Q622 282 622 298H18Q18 282 2 282V18Q18 18 18 2Z"/>
        <rect x="12" y="12" width="616" height="276"/>
    </svg>
    <div class="content">
        <h1>THE READING ARCHIVE</h1>
        <div class="rule"></div>
        <div class="record">
            <div class="total">
                <span class="subtitle">A Record of Visits</span>
                <span class="number"><c:out value="${count}"/></span>
                <span class="label">${count == 1 ? 'TOTAL VISIT' : 'TOTAL VISITS'}</span>
            </div>
            <c:if test="${count > 0}">
                <div class="log">
                    <c:forEach items="${visits}" var="visit" begin="${count > 3 ? count - 3 : 0}">
                        <span class="stamp"><fmt:formatDate value="${visit}" pattern="MMM dd, yyyy"/></span>
                    </c:forEach>
                    <span class="label">VISIT LOG</span>
                </div>
            </c:if>
        </div>
    </div>
</main>
<nav class="actions">
    <a class="button" href="/">Visit +1</a>
    <form action="/double" method="post"><button class="button" type="submit">Add 2</button></form>
    <form action="/reset" method="post"><button class="button solid" type="submit">Reset &#10022;</button></form>
</nav>
</body>
</html>
