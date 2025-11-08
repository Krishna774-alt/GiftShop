package servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.User;
import service.UserService;
import serviceimpl.UserServiceImpl;

@WebServlet("/updateProfile")
public class UpdateProfileServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserService userService = new UserServiceImpl();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Get form data
        String fullName = request.getParameter("fullName");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String state = request.getParameter("state");
        String pincode = request.getParameter("pincode");

        // Update user object
        loggedUser.setFullName(fullName);
        loggedUser.setPhone(phone);
        loggedUser.setAddress(address);
        loggedUser.setCity(city);
        loggedUser.setState(state);
        loggedUser.setPincode(pincode);

        boolean updated = userService.updateUser(loggedUser);

        if (updated) {
            session.setAttribute("loggedUser", loggedUser);
            session.setAttribute("profileMsg", "Profile updated successfully!");
        } else {
            session.setAttribute("profileMsg", "Failed to update profile. Try again!");
        }

        response.sendRedirect("profile.jsp");
    }
}

