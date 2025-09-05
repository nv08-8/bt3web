<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Category</title>
</head>
<body>
	<h2>Edit Category</h2>

	<c:url var="actionUrl" value="/admin/category/edit" />
	<form action="${actionUrl}" method="post" enctype="multipart/form-data">
		<input type="hidden" name="id" value="${category.id}" />

		<div>
			<label>Name:</label> <input type="text" name="name"
				value="${category.name}" required />
		</div>

		<div>
			<c:if test="${not empty category.icon}">
				<c:url var="imgUrl" value="/image">
					<c:param name="fname" value="${category.icon}" />
				</c:url>
				<img src="${imgUrl}" width="120" alt="${category.name}" />
			</c:if>
			<label>New Icon (optional):</label> <input type="file" name="icon"
				accept="image/*" />
		</div>

		<button type="submit">Save</button>
		<button type="reset">Reset</button>
	</form>

	<p>
		<a href="<%=request.getContextPath()%>/admin/category/list">Back
			to list</a>
	</p>
</body>
</html>