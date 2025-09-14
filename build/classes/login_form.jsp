<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<title>login_form.jsp</title>

<%
	response.setHeader("Cache-Control","no-store");
	response.setDateHeader("Expires", 0);
	response.setHeader("Pragma", "no-cache");
	
	if (request.getProtocol().equals("HTTP/1.1")) {
		response.setHeader("Cache-Control", "no-store");
// 		response.setHeader("Cache-Control", "no-cache");
	}
%>

</head>
<body>

<form name="myForm" method="POST" action="loginProcess.do">

	<table>
		<tr>
			<td>ID : </td>
			<td><input type="text" name="id" value=""/></td>
		</tr>
		<tr>
			<td>PW : </td>
			<td><input type="text" name="password" value=""/></td>
		</tr>
		<tr align="center">
			<td colspan=2><input type="submit" value="로그인"/></td>
		</tr>
	</table>    
</form>

</body>
</html>