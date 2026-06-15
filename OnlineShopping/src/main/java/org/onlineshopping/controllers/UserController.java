package org.onlineshopping.controllers;

import org.onlineshopping.userdao.User;
import org.onlineshopping.userdao.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
public class UserController {

	@Autowired
	UserDao userDao;

	@RequestMapping("/login")
	public String prepareUserLogin(Model data) {
		data.addAttribute("objUser", new User());
		return "login";
	}

	@RequestMapping(value = "/authenticate", method = RequestMethod.POST)
	public String checkUser(@ModelAttribute("objUser") User objUser) {

		boolean userExistence = userDao.checkUserAndPassword(objUser);
		if (userExistence) {
			System.out.println("user existence: " + userExistence);

			return "redirect:category";
		} else {
			return "redirect:login?error=true";
		}

	}
//
//	@RequestMapping("/category")
//	public String displayCategory() {
//		return "category";
//	}

}
