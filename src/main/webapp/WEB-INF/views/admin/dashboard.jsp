<%@ include file="../common/header.jspf" %>
<div class="container">
    <h1>Admin &mdash; Candidate Management</h1>

    <a class="btn" href="${pageContext.request.contextPath}/admin/candidates/new">+ Add Candidate</a>
    <br><br>

    <table>
        <thead>
        <tr>
            <th>Name</th>
            <th>Party</th>
            <th>Votes</th>
            <th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="candidate" items="${candidates}">
            <tr>
                <td>${candidate.name}</td>
                <td>${candidate.party}</td>
                <td>${candidate.voteCount}</td>
                <td class="actions">
                    <a href="${pageContext.request.contextPath}/admin/candidates/${candidate.id}/edit">Edit</a>
                    <form style="display:inline" action="${pageContext.request.contextPath}/admin/candidates/${candidate.id}/delete" method="post"
                          onsubmit="return confirm('Delete this candidate? This cannot be undone.');">
                        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
                        <button type="submit" class="btn-danger" style="padding:2px 10px; font-size:12px;">Delete</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty candidates}">
            <tr><td colspan="4">No candidates added yet.</td></tr>
        </c:if>
        </tbody>
    </table>
</div>
<%@ include file="../common/footer.jspf" %>
