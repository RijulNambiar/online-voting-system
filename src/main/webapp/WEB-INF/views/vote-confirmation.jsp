<%@ include file="common/header.jspf" %>
<div class="container">
    <h1>Vote Status</h1>

    <c:if test="${not empty message}">
        <div class="alert alert-success">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert alert-error">${error}</div>
    </c:if>

    <a class="btn" href="${pageContext.request.contextPath}/results">View Live Results</a>
    &nbsp;
    <a class="btn" href="${pageContext.request.contextPath}/dashboard">Back to Dashboard</a>
</div>
<%@ include file="common/footer.jspf" %>
