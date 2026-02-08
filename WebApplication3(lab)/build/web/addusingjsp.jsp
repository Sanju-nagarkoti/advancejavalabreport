<%-- 
    Document   : addusingjsp
    Created on : Feb 8, 2026, 8:52:02 AM
    Author     : asus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <%
  int n1 = Integer.parseInt(request.getParameter("num1"));
  int n2 = Integer.parseInt(request.getParameter("num2"));
  int sum = n1 + n2;
%>

Sum is: <%= sum %>

    </body>
</html>
