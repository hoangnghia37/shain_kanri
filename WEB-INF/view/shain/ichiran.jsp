<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="shain.mode.Shain" %>
<%
	request.setCharacterEncoding("UTF-8");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>社員一覧</title>
</head>
<body>
    <h1>社員一覧</h1>

    <table border="1">
         <tr>
            <th>社員番号</th>
            <th>氏名</th>
            <th>メールアドレス</th>
        </tr>
        <%
          //バックエンド：List<Shain> shainList = new ArrayList<>();
        List<Shain> shainList = (List<Shain>) request.getAttribute("shainList");
        
        for (Shain shain : shainList) {
        %>
        <tr>
            <td><%= shain.getShainId() %></td>
            <td><%= shain.getShainMei() %></td>
            <td><%= shain.getMailAddress() %></td>
         </tr>
         <%
         }
         %>
     </table>
</body>
</html>
