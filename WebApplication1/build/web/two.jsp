<%-- 
    Document   : two
    Created on : Jan 11, 2026, 8:11:48 AM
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
        <form method="get" action="#">
            <input type="text" name="word"/>
            <input type="submit" value="submit" /> 
            <%
            String w = request.getParameter("word");
            if(w!=null){
            out.println(w);
            out.println(w.toUpperCase());
            out.println(w.length());
            StringBuffer sb = new StringBuffer(w);
            out.println(sb.reverse());
                }
            %>
            
        </form>
    </body>
</html>

