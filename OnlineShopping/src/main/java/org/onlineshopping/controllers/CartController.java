package org.onlineshopping.controllers;

import org.onlineshopping.cartdao.CartDao;
import org.onlineshopping.cartdao.ProductCart;
import org.onlineshopping.productdao.Product;
import org.onlineshopping.productdao.ProductDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class CartController {

	@Autowired
	CartDao cartDao;

	@Autowired
	ProductDao productDao;

	@RequestMapping("/addToCart")
	public String addToCart(@RequestParam("productId") int productId, HttpSession session) {

		Product prod = productDao.getProductById(productId);

		ProductCart userCart = (ProductCart) session.getAttribute("sessionCart");

		if (userCart == null) {
			userCart = new ProductCart();
			session.setAttribute("sessionCart", userCart);
		}

		cartDao.addToCart(userCart, prod);
		return "forward:product";
	}

}
