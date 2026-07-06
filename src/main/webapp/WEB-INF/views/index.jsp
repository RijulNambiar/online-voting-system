<%@ include file="common/header.jspf" %>
<div class="container">
    <h1>Welcome to the Online Voting System</h1>
    <p>A secure platform for conducting elections online &mdash; register as a voter, browse candidates,
        cast your ballot, and view live results.</p>
    <br>
    <a class="btn" href="${pageContext.request.contextPath}/register">Register to Vote</a>
    &nbsp;
    <a class="btn" href="${pageContext.request.contextPath}/login">Login</a>
</div>
<%@ include file="common/footer.jspf" %>
