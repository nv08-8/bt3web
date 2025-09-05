<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Trang chủ</title>
</head>
<body>
	<form action="${pageContext.request.contextPath}/logout" method="post">
		<h2>Trang chủ của manager</h2>
		<button class="btn-u btn-u-sea-shop btn-block margin-bottom-20"
			type="submit">Đăng xuất</button>
	</form>
</body>
</html>