<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<fmt:setLocale value="en_US"/>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fruit Store</title>
    <link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Baloo+2:wght@700&family=M+PLUS+Rounded+1c:wght@500;800&display=swap">
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <main class="panel">
        <h1>Fruit Store</h1>
        <p class="challenge">Challenge 23: Fruity Loops</p>
        <table>
            <thead>
                <tr>
                    <th scope="col">Name</th>
                    <th scope="col">Price</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="fruit" items="${fruits}">
                    <tr class="${fn:startsWith(fruit.name, 'G') ? 'g-fruit' : ''}">
                        <td><c:out value="${fruit.name}"/></td>
                        <td><fmt:formatNumber value="${fruit.price}" type="currency"/></td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </main>
</body>
</html>
