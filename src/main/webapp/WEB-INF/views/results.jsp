<%@ include file="common/header.jspf" %>
<div class="container">
    <h1>Election Results</h1>
    <p>Total votes cast: <strong>${totalVotes}</strong></p>
    <br>

    <c:if test="${empty candidates}">
        <p>No candidates available.</p>
    </c:if>

    <c:forEach var="candidate" items="${candidates}">
        <c:set var="pct" value="${totalVotes > 0 ? (candidate.voteCount * 100.0 / totalVotes) : 0}" />
        <div class="candidate-card" style="display:block;">
            <h3>${candidate.name} <span style="font-weight:400; color:#666;">(${candidate.party})</span></h3>
            <p>${candidate.voteCount} votes &mdash; <fmt:formatNumber value="${pct}" maxFractionDigits="1"/>%</p>
            <div class="progress-bar-bg">
                <div class="progress-bar-fill" style="width: ${pct}%;"></div>
            </div>
        </div>
    </c:forEach>
</div>
<%@ include file="common/footer.jspf" %>
