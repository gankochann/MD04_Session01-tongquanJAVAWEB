<%@ page import="java.util.List" %>
<%@ page import="com.data.demo.Customer" %><%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 31/07/2025
  Time: 11:44 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<table border="1">
<tr>
    <th>ID</th>
    <th>NAME</th>
    <th>BIRTHDAY</th>
    <th>ADDRESS</th>
    <th>IMAGE</th>
</tr>
    <%
        List<Customer> customerList = (List<Customer>) request.getAttribute("customerList");
        for(Customer c : customerList) {
    %>
    <tr>
        <td><%=c.getId()%></td>
        <td><%=c.getName()%></td>
        <td><%=c.getBirthDate()%></td>
        <td><%=c.getAddress()%></td>
        <td>
            <img src="<%=c.getUrl()%>" width="100" height="100">
        </td>

    </tr>
    <% }%>


</table>
</body>
</html>
