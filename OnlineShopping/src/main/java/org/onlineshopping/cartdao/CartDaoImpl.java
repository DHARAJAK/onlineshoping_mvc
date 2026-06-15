package org.onlineshopping.cartdao;

import java.util.ArrayList;

import org.onlineshopping.productdao.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class CartDaoImpl implements CartDao {

	@Override
	public boolean addToCart(ProductCart userCart, Product product) {
		if (product == null || userCart == null)
			return false;
		userCart.setCart(product);
		return true;
	}
}
