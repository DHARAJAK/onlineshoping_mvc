<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Shopping Cart</title>
</head>
<body>
	<h2>🛒 Your Cart (Loaded Directly From Session)</h2>

	<c:choose>
		<c:when
			test="${empty sessionScope.sessionCart or empty sessionScope.sessionCart.cart}">
			<p>Your cart is empty!</p>
			<a href="product">Go buy something</a>
		</c:when>

		<c:otherwise>
			<table border='1'>
				<tr>
					<th>Product Name</th>
					<th>Product Description</th>
					<th>Price</th>
				</tr>

				<c:forEach var="item" items="${sessionScope.sessionCart.cart}">
					<tr>
						<td>${item.getProductName()}</td>
						<td>${item.getProductDescription()}</td>
						<td>$${item.getProductPrice()}</td>
					</tr>
				</c:forEach>
			</table>

			<p>
				<strong>Total Items:
					${sessionScope.sessionCart.cart.size()}</strong>
			</p>
			<a href="product">Continue Shopping</a>
		</c:otherwise>
	</c:choose>
</body>
</html>