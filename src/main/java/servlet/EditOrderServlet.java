package servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import service.OrderService;
import serviceimpl.OrderServiceImpl;

@WebServlet("/editOrder")
public class EditOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OrderService orderService = new OrderServiceImpl();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // ✅ Correct parameter names (camelCase)
        String orderIdParam = request.getParameter("orderId");
        String orderStatus = request.getParameter("orderStatus");
        String paymentStatus = request.getParameter("paymentStatus");

        // ✅ Debugging
        System.out.println("DEBUG: orderId = " + orderIdParam);
        System.out.println("DEBUG: orderStatus = " + orderStatus);
        System.out.println("DEBUG: paymentStatus = " + paymentStatus);

        if (orderIdParam == null || orderIdParam.isEmpty()) {
            session.setAttribute("message", "❌ Invalid Order ID. Please try again.");
            response.sendRedirect("orders");
            return;
        }

        int orderId = Integer.parseInt(orderIdParam);

        boolean ok = orderService.updateOrderStatus(orderId, orderStatus, paymentStatus);

        if (ok) {
            session.setAttribute("message", "✅ Order Updated Successfully!");
            response.sendRedirect("orders");
        } else {
            session.setAttribute("message", "❌ Update Failed! Please try again.");
            response.sendRedirect("orders");
        }
    }
}



