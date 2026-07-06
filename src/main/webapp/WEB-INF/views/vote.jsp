<%@ include file="common/header.jspf" %>
<div class="container">
    <h1>Cast Your Vote</h1>

    <c:choose>
        <c:when test="${alreadyVoted}">
            <div class="alert alert-success">You have already cast your vote. Thank you for participating!</div>
            <a class="btn" href="${pageContext.request.contextPath}/results">View Results</a>
        </c:when>
        <c:otherwise>
            <c:if test="${empty candidates}">
                <p>No candidates have been added yet. Please check back later.</p>
            </c:if>
            <form action="${pageContext.request.contextPath}/vote" method="post">
                <c:forEach var="candidate" items="${candidates}">
                    <div class="candidate-card">
                        <div class="info">
                            <h3>${candidate.name}</h3>
                            <p>${candidate.party}</p>
                            <p>${candidate.bio}</p>
                        </div>
                        <div>
                            <label>
                                <input type="radio" name="candidateId" value="${candidate.id}" required>
                                Select
                            </label>
                        </div>
                    </div>
                </c:forEach>
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                <c:if test="${not empty candidates}">
                    <button type="submit">Submit Vote</button>
                </c:if>
            </form>
        </c:otherwise>
    </c:choose>
</div>
<%@ include file="common/footer.jspf" %>
