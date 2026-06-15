package org.onlineshopping.productdao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;

public class ProductDaoImpl implements ProductDao {

	@Autowired
	SessionFactory hibernateFactory;

	@Override
	public List<Product> getAllProductByCategoryId(Integer categoryId) throws ProductDaoException {
		Session session = hibernateFactory.openSession();
		Query<Product> qt = session.createQuery("from Product p where p.categoryId = ?1", Product.class);

		qt.setParameter(1, categoryId);

		return (List<Product>) qt.getResultList();
	}

	public Product getProductById(Integer productId) {
		Session session = hibernateFactory.openSession();
		Query<Product> qt = session.createQuery("from Product p where p.productId = ?1", Product.class);

		qt.setParameter(1, productId);

		Product p = (Product) qt.uniqueResult();
		return p;
	}

}
