<%@ include file="common/header.jspf" %>
<div class="container">
    <h1>Login</h1>

    <c:if test="${param.error == 'true'}">
        <div class="alert alert-error">Invalid email or password.</div>
    </c:if>
    <c:if test="${param.logout == 'true'}">
        <div class="alert alert-success">You have been logged out.</div>
    </c:if>
    <c:if test="${not empty success}">
        <div class="alert alert-success">${success}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="post">
        <div class="field">
            <label for="username">Email</label>
            <input type="email" id="username" name="username" required autofocus>
        </div>
        <div class="field">
            <label for="password">Password</label>
            <input type="password" id="password" name="password" required>
        </div>
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
        <button type="submit">Login</button>
    </form>

    <p style="margin-top:16px; font-size:13px; color:#666;">
        Don't have an account? <a href="${pageContext.request.contextPath}/register">Register here</a>.
    </p>
    <p style="margin-top:8px; font-size:12px; color:#999;">
        Admin demo login: admin@voting.system / Admin@123
    </p>
</div>
<%@ include file="common/footer.jspf" %>
