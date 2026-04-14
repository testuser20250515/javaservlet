<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../html/header.html" %>

<% request.setCharacterEncoding("UTF-8"); %>
<p>こんにちは、<%=request.getParameter("user") %>さん！</p>

<%@include file="../html/footer.html" %>