<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입</title>
<link  rel="stylesheet" href="../resources/css/test.css"> 
</head>
<body>

	<h2>회원 가입</h2>
	<hr>
	<form action="joinOk">
		아이디 : <input type="text" name="memberid"><br><br>
		비밀번호 : <input type="password" name="memberpw"><br><br> 
		이름 : <input type="text" name="membername"><br><br>
		전화번호 : <input type="text" name="memberphone"><br><br>
		<button><img alt="" src="../resources/img/login.png"> 로그인</button>
	</form>
</body>
</html>