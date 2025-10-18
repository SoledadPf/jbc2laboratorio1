<%--
  Created by IntelliJ IDEA.
  User: SoledadPf
  Date: 15/10/2025
  Time: 13:34
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>Title</title>
  </head>
  <body>
  <h1>¡Hola ${nombre != null ? nombre : 'Mundo'}!</h1>
  <p>Vista JSP servida por Spring MVC.</p>
  <p><a href="<%= request.getContextPath() %>/">Volver</
  </body>
</html>
