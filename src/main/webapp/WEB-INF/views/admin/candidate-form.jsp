<%@ include file="../common/header.jspf" %>
<div class="container">
    <h1>${candidate.id != null ? 'Edit Candidate' : 'Add Candidate'}</h1>

    <form action="${pageContext.request.contextPath}/admin/candidates${candidate.id != null ? '/'.concat(candidate.id) : ''}"
          method="post">
        <div class="field">
            <label for="name">Name</label>
            <input type="text" id="name" name="name" value="${candidate.name}" required>
        </div>
        <div class="field">
            <label for="party">Party</label>
            <input type="text" id="party" name="party" value="${candidate.party}" required>
        </div>
        <div class="field">
            <label for="bio">Bio</label>
            <textarea id="bio" name="bio" rows="4">${candidate.bio}</textarea>
        </div>
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">
        <button type="submit">${candidate.id != null ? 'Update' : 'Create'}</button>
        <a class="btn" style="background:#888;" href="${pageContext.request.contextPath}/admin">Cancel</a>
    </form>
</div>
<%@ include file="../common/footer.jspf" %>
