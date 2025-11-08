package servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import model.CartItem;
import model.Order;
import model.User;
import service.OrderService;
import serviceimpl.OrderServiceImpl;

@WebServlet("/placeOrder")
public class PlaceOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OrderService orderService = new OrderServiceImpl();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("loggedUser");
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        if (cart == null || cart.isEmpty()) {
            response.sendRedirect("cart.jsp");
            return;
        }

        double totalAmount = 0;
        for (CartItem item : cart) {
            totalAmount += item.getPrice() * item.getQuantity();
        }

        Order order = new Order();
        order.setUserId(user.getUserId());
        order.setTotalAmount(totalAmount);

        boolean success = orderService.placeOrder(order, cart);

        if (success) {
            session.removeAttribute("cart");
            request.setAttribute("order", order);
            RequestDispatcher rd = request.getRequestDispatcher("order_success.jsp");
            rd.forward(request, response);
        } else {
            response.getWriter().println("<h3>Order Failed. Please try again.</h3>");
        }
    }
}

