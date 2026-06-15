package org.onlineshopping.categorydao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;

public class CategoryDaoImpl implements CategoryDao {

	@Autowired
	SessionFactory hibernateFactory;

	@SuppressWarnings("unchecked")
	@Override
	public List<Category> getAllCategories() {

		Session session = hibernateFactory.openSession();

		return (List<Category>) session.createQuery("from Category", Category.class).getResultList();

	}

}
