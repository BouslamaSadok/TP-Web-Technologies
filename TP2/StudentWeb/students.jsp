<%@ page import="java.sql.*" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>
</head>
<body>

<h1>Student list</h1>
<c:if test="${empty param.name}">
    <p>Please provide a student name.</p>
</c:if>

<c:if test="${not empty param.name}">
    <p>Student name:
        <c:out value="${param.name}" />
    </p>
</c:if>
<h2>Numbers from 1 to 5</h2>

<c:forEach var="i" begin="1" end="5">
    <p>Number: ${i}</p>
</c:forEach>
<h2>Using c:set</h2>

<c:set var="student" value="Mohamed" />

<p>Student: ${student}</p>
<%
String url = "jdbc:postgresql://[::1]:5432/webtp";
String user = System.getenv("DB_USER");
String password = System.getenv("DB_PASSWORD");

String sql = "SELECT id, name, section, grade FROM students";

try {
    Class.forName("org.postgresql.Driver");

    try (
        Connection con = DriverManager.getConnection(url, user, password);
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()
    ) {
%>

<table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Section</th>
        <th>Grade</th>
    </tr>

    <%
        while (rs.next()) {
    %>
    <tr>
        <td><%= rs.getInt("id") %></td>
        <td><%= rs.getString("name") %></td>
        <td><%= rs.getString("section") %></td>
        <td><%= rs.getDouble("grade") %></td>
    </tr>
    <%
        }
    %>
</table>

<%
    }
} catch (Exception e) {
    out.println("<p>Database error: " + e.getMessage() + "</p>");
}
%>

</body>
</html>
