<%--
  Created by IntelliJ IDEA.
  User: phamn
  Date: 31/07/2025
  Time: 11:18 CH
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form method="POST" action="/money" style="border: 3px solid black ; width: 400px ;text-align: center ; padding: 20px" >
    <h1>CHUYEN DOI TIEN TE</h1><br>
    <label>RATE</label><br>
    <input placeholder="enter your rate" name="rate" style="width: 300px ; height: 35px ; margin: 10px ; padding: 10px"><br>
    <label>USD</label><br>
    <input placeholder="enter your usd" name="usd" style="width: 300px ; height: 35px ;  margin: 10px ; padding: 10px"><br>
    <button style="width: 100px ; background-color: blue ; color: white ; border: none ; border-radius: 5px ; text-align: center ; padding: 10px ; margin: 10px" >Convert</button><br>
</form>

<div style="border: 3px solid black ; width: 300px">
    <p>RATE : ${rate}</p>
    <p>USD : ${usd}</p>
    <p>TOTAL : ${total} -VND</p>

</div>


</body>
</html>
