<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<title>Shopping Categories</title>
</head>
<body>

	<h2>Welcome to Online Shopping</h2>
	<h3>Available Categories:</h3>

	<table border="1">
		<thead>
			<tr>
				<th>Category Name</th>
				<th>Category Description</th>
				<th>Category Image</th>
				<th>Product List</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="cat" items="${objCategoryList}">
				<tr>
					<td>${cat.categoryName}</td>
					<td>${cat.categoryDescription }</td>
					<td><img
						src="${pageContext.request.contextPath}/images/${cat.categoryImageUrl}"
						alt="${cat.categoryName}" width="150px" height="100px" /></td>
					<td><a href="product?categoryId=${cat.categoryId}">View
							Products</a></td>
				</tr>
			</c:forEach>
		</tbody>
	</table>



</body>
</html>