package org.onlineshopping.userdao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;

public class UserDaoImpl implements UserDao {

	@Autowired
	private SessionFactory hibernateFactory;

	@Override
	public boolean checkUserAndPassword(User user) throws UserDaoException {

		Session session = hibernateFactory.openSession();

		System.out.println("Dao debug");
		System.out.println("User Email :" + user.getEmail());
		System.out.println("User Password" + user.getPassword());

		Query<User> q = session.createQuery("from User u where u.email = ?1", User.class);

		q.setParameter(1, user.getEmail());

		User usero = (User) q.uniqueResult();
		System.out.println(usero.getEmail());
		System.out.println(usero.getPassword());

		if (usero != null && usero.getPassword().equals(user.getPassword())) {
			return true;
		}

		return false;
	}

}
