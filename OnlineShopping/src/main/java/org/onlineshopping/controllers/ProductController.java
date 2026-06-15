package org.onlineshopping.controllers;

import java.util.List;

import org.onlineshopping.productdao.Product;
import org.onlineshopping.productdao.ProductDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpSession;

@Controller
public class ProductController {

	@Autowired
	ProductDao productDao;

	@RequestMapping("/product")
	public String displayAllProduct(@RequestParam(value = "categoryId", required = false) Integer catId,
			HttpSession session, Model model) {

		if (catId == null) {
			catId = (Integer) session.getAttribute("lastViewCategoryId");
		} else {
			session.setAttribute("lastViewCategoryId", catId);
		}

		if (catId != null) {
			List<Product> productList = productDao.getAllProductByCategoryId(catId);

			model.addAttribute("productList", productList);
		}

		return "product";
	}

	@RequestMapping("/listcart")
	public String listCart(HttpSession session) {

		return "listCart";

	}

}
