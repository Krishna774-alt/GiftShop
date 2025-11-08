package serviceimpl;

import service.UserService;
import dao.UserDAO;
import daoimpl.UserDAOImpl;
import model.User;
import java.util.List;

public class UserServiceImpl implements UserService {

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    public boolean registerUser(User user) {
        return userDAO.addUser(user);
    }

    @Override
    public User loginUser(String email, String password) {
        return userDAO.getUserByEmailAndPassword(email, password);
    }

    @Override
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    @Override
    public User getUserById(int id) {
        return userDAO.getUserById(id);
    }

    @Override
    public boolean updateUser(User user) {
        return userDAO.updateUser(user);
    }

    @Override
    public boolean deleteUser(int id) {
        return userDAO.deleteUser(id);
    }
}

