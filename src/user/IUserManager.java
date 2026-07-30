package user;

import java.util.List;

public interface IUserManager {
	boolean create(User user);
	User searchByUserId(String userId) throws UserIdNotFoundException;
	User update(String userId, User user) throws UserIdNotFoundException;
	boolean delete(String userId) throws UserIdNotFoundException;
	User login(String userId, String password) throws UserIdNotFoundException;
}
