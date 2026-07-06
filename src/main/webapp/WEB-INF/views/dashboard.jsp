<%@ include file="common/header.jspf" %>
<div class="container">
    <h1>Dashboard</h1>
    <p>Welcome, <sec:authentication property="name"/>.</p>

    <div class="dashboard-links" style="margin-top:20px;">
        <sec:authorize access="hasRole('VOTER')">
            <a class="btn" href="${pageContext.request.contextPath}/vote">Cast / View My Vote</a>
        </sec:authorize>
        <br>
        <a class="btn" href="${pageContext.request.contextPath}/results">View Election Results</a>
        <sec:authorize access="hasRole('ADMIN')">
            <br>
            <a class="btn" href="${pageContext.request.contextPath}/admin">Manage Candidates (Admin)</a>
        </sec:authorize>
    </div>
</div>
<%@ include file="common/footer.jspf" %>
