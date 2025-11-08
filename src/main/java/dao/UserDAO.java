package dao;

import java.util.List;
import model.User;

public interface UserDAO {
    boolean addUser(User user);
    User getUserByEmail(String email);
    User getUserByEmailAndPassword(String email, String password);
    List<User> getAllUsers();
    boolean updateUser(User user);
    boolean deleteUser(int userId);
    User getUserById(int id);
}
