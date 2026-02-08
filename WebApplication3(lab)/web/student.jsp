<jsp:useBean id="s" class="bean.Student" scope="request" />

<jsp:setProperty name="s" property="name" value="Sanju" />
<jsp:setProperty name="s" property="faculty" value="BCA" />
<jsp:setProperty name="s" property="age" value="21" />

<html>
<head>
    <title>Student Details</title>
</head>
<body>

<h2>Student Information</h2>

Name: <jsp:getProperty name="s" property="name" /><br>
Faculty: <jsp:getProperty name="s" property="faculty" /><br>
Age: <jsp:getProperty name="s" property="age" /><br>

</body>
</html>
