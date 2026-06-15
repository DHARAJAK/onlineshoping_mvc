package org.onlineshopping.controllers;

import java.util.List;

import org.onlineshopping.categorydao.Category;
import org.onlineshopping.categorydao.CategoryDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CategoryController {

	@Autowired
	CategoryDao categoryDao;

	@RequestMapping("/category")
	public String displayAllCategories(Model mv) {

		List<Category> categoryList = categoryDao.getAllCategories();

		mv.addAttribute("objCategoryList", categoryList);

		return "category";
	}
}
