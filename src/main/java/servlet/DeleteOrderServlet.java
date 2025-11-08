package servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import service.OrderService;
import serviceimpl.OrderServiceImpl;

@WebServlet("/deleteOrder")
public class DeleteOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private OrderService orderService = new OrderServiceImpl();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        String idStr = request.getParameter("id");

        if (idStr != null && !idStr.isEmpty()) {
            try {
                int orderId = Integer.parseInt(idStr);
                boolean deleted = orderService.deleteOrder(orderId);

                if (deleted) {
                    session.setAttribute("message", "✅ Order Deleted Successfully!");
                } else {
                    session.setAttribute("message", "❌ Failed to Delete Order. Please try again.");
                }
            } catch (Exception e) {
                e.printStackTrace();
                session.setAttribute("message", "⚠️ Error deleting order: " + e.getMessage());
            }
        } else {
            session.setAttribute("message", "⚠️ Invalid Order ID!");
        }

        response.sendRedirect("orders");
    }
}



