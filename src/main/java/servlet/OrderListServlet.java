package servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.Order;
import model.User;
import service.OrderService;
import serviceimpl.OrderServiceImpl;

@WebServlet("/orders")
public class OrderListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OrderService orderService = new OrderServiceImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedUser");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        List<Order> orders;

        if ("Admin".equalsIgnoreCase(user.getRole())) {
            orders = orderService.getAllOrders();
            request.setAttribute("isAdmin", true);
        } else {
            orders = orderService.getOrdersByUserId(user.getUserId());
            request.setAttribute("isAdmin", false);
        }

        request.setAttribute("orders", orders);
        RequestDispatcher rd = request.getRequestDispatcher("orders.jsp");
        rd.forward(request, response);
    }
}


