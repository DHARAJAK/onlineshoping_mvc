package org.onlineshopping.cartdao;

import java.util.ArrayList;

import org.onlineshopping.productdao.Product;

public interface CartDao {

//	public ArrayList<Product> getCart() throws CartDaoException;

//	public boolean addToCart(Product product) throws CartDaoException;

	boolean addToCart(ProductCart userCart, Product product);

//	boolean addToCart(ProductCart userCart, Product product);

}
