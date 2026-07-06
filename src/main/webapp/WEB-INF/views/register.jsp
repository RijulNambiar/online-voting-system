<%@ include file="common/header.jspf" %>
<div class="container">
    <h1>Voter Registration</h1>

    <c:if test="${not empty error}">
        <div class="alert alert-error">${error}</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/register" method="post">
        <div class="field">
            <label for="fullName">Full Name</label>
            <input type="text" id="fullName" name="fullName" required>
        </div>
        <div class="field">
            <label for="voterIdNumber">Voter ID Number</label>
            <input type="text" id="voterIdNumber" name="voterIdNumber" required>
        </div>
        <div class="field">
            <label for="email">Email</label>
            <input type="email" id="email" name="email" required>
        </div>
        <div class="field">
            <label for="password">Password (min. 8 characters)</label>
            <input type="password" id="password" name="password" minlength="8" required>
        </div>
        <div class="field">
            <label for="confirmPassword">Confirm Password</label>
            <input type="password" id="confirmPassword" name="confirmPassword" minlength="8" required>
        </div>
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
        <button type="submit">Register</button>
    </form>

    <p style="margin-top:16px; font-size:13px; color:#666;">
        Already registered? <a href="${pageContext.request.contextPath}/login">Login here</a>.
    </p>
</div>
<%@ include file="common/footer.jspf" %>
