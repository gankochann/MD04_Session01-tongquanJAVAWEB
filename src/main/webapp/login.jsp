<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Đăng Nhập</title>
</head>
<body>
<%
    String message = request.getAttribute("message") != null ? (String) request.getAttribute("message") : "";
    if (!message.isEmpty()) {
%>
<h2 style="color: red"><%= message %></h2>
<% } %>
<form style="border: 2px solid black; padding: 15px; margin: 15px; width: 300px" action="/login" method="POST">
    <h2>DANG NHAP</h2>
    <input placeholder="Tên đăng nhập" name="name" value="<%= request.getAttribute("name") != null ? request.getAttribute("name") : "" %>"
    style="width: 280px ; height: 30px; border-radius: 5px; padding: 15px ; margin: 10px"><br>
    <input placeholder="Mật khẩu" name="password" type="password" value="<%= request.getAttribute("password") != null ? request.getAttribute("password") : "" %>"
style="width: 280px ; height: 30px; border-radius: 5px ;padding: 15px; margin: 10px"><br>
    <button type="submit" style="border-radius: 5px; background-color: green; color: white; text-align: center ; padding: 15px;
width: 100px ; height: 30px ;margin: 10px ;align-items: center">Gửi</button>
</form>
</body>
</html>