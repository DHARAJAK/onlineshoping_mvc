package org.onlineshopping.cartdao;

import java.util.ArrayList;

import org.onlineshopping.productdao.Product;

public class ProductCart {

	ArrayList<Product> cart = new ArrayList<>();

	public ArrayList<Product> getCart() {
		return cart;
	}

	public void setCart(Product product) {
		this.cart.add(product);
	}

	public ProductCart() {

	}

}
