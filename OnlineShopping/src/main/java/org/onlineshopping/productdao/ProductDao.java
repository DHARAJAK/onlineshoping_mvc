package org.onlineshopping.productdao;

import java.util.List;

public interface ProductDao {

	public List<Product> getAllProductByCategoryId(Integer categoryId) throws ProductDaoException;

	public Product getProductById(Integer productId);
}
