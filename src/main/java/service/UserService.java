package service;

import model.User;
import java.util.List;

public interface UserService {
    boolean registerUser(User user);
    User loginUser(String email, String password);
    List<User> getAllUsers();
    User getUserById(int id);
    boolean updateUser(User user);
    boolean deleteUser(int id);
}
