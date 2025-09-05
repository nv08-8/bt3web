<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Category</title>
</head>
<body>
	<h2>Add Category</h2>
	<form action="add" method="post" enctype="multipart/form-data">
		<div>
			<label>Name:</label> <input type="text" name="name"
				placeholder="Category name" required />
		</div>
		<div>
			<label>Icon:</label> <input type="file" name="icon" accept="image/*" />
		</div>
		<button type="submit">Add</button>
		<button type="reset">Reset</button>
	</form>
	<p>
		<a href="<%=request.getContextPath()%>/admin/category/list">Back
			to list</a>
	</p>
</body>
</html>