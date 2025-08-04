<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 31/07/2025
  Time: 12:50 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h1>day la trang HOME</h1>
<%--<h2>Xin chao : ${name}</h2>--%>
<% String ten =(String) request.getAttribute("name") ;
    out.print("name : " + ten);
%>;

</body>
</html>
