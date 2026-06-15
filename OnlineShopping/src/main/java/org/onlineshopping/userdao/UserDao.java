package org.onlineshopping.userdao;

public interface UserDao {

	public boolean checkUserAndPassword(User user) throws UserDaoException;

}
