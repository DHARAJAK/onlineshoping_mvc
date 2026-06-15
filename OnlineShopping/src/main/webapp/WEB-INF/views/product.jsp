<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<table border='1'>
		<tr>
			<th>Product Name</th>
			<th>Product Description</th>
			<th>Product Image</th>
			<th>Product Price</th>
			<th>Add to Cart</th>
		</tr>

		<c:forEach var="prod" items="${productList}">
			<tr>
				<td>${prod.getProductName() }</td>
				<td>${prod.getProductDescription() }</td>
				<td><img
					src="${pageContext.request.contextPath}/images/${prod.getProductImageUrl()}"
					alt="${prod.getProductName() }" height="100px" width="150px" /></td>
				<td>${prod.getProductPrice() }</td>
				<td><a href="addToCart?productId=${prod.getProductId()}">Add
						to Cart</a></td>
			</tr>
		</c:forEach>
	</table>
	<br>

	<h2>
		<a href="listcart">View Cart</a>
	</h2>

</body>
</html>