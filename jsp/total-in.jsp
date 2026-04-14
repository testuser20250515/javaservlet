<%@page contentType="text/html; charset=UTF-8" %>
<%@include file="../html/header.html" %>

<form action="total-out.jsp" method="post">
    <input type="text" name="price">円×
    <input type="text" name="count">個=
    <br>
    <input type="submit" value="計算">
</form>

<%@include file="../html/footer.html" %>