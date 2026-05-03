<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Error</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container form-container">
        <h2 style="color: #dc3545;">An Error Occurred</h2>
        <p class="error-message">${error}</p>
        <a href="${pageContext.request.contextPath}/books" class="btn btn-primary">Back to Library</a>
    </div>
</body>
</html>
