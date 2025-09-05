<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Category List</title>
</head>
<body>
	<h2>Category List</h2>
	<p>
		<a href="<c:url value='/admin/category/add'/>">+ Add New</a>
	</p>
	<table border="1" cellpadding="8" cellspacing="0">
		<thead>
			<tr>
				<th>#</th>
				<th>Icon</th>
				<th>Name</th>
				<th>Action</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="cate" items="${cateList}" varStatus="st">
				<tr>
					<td>${st.index + 1}</td>
					<c:url var="imgUrl" value="/image">
						<c:param name="fname" value="${cate.icon}" />
					</c:url>
					<td><img src="${imgUrl}" width="100" height="80"
						alt="${cate.name}" /></td>
					<td>${cate.name}</td>
					<td><a
						href="<c:url value='/admin/category/edit?id=${cate.id}'/>">Edit</a>
						| <a href="<c:url value='/admin/category/delete?id=${cate.id}'/>"
						onclick="return confirm('Delete this item?')">Delete</a></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>
</body>
</html>