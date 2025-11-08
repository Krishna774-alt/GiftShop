package serviceimpl;

import service.OrderService;
import dao.OrderDAO;
import daoimpl.OrderDAOImpl;
import model.Order;
import model.CartItem;
import java.util.List;

public class OrderServiceImpl implements OrderService {

    // ✅ Define the OrderDAO object here (this was missing)
    private OrderDAO orderDAO = new OrderDAOImpl();

    @Override
    public boolean placeOrder(Order order, List<CartItem> cart) {
        return orderDAO.addOrder(order, cart);
    }

    @Override
    public Order getOrderById(int id) {
        return orderDAO.getOrderById(id);
    }

    @Override
    public List<Order> getOrdersByUserId(int userId) {
        return orderDAO.getOrdersByUserId(userId);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderDAO.getAllOrders();
    }

    @Override
    public boolean updateOrderStatus(int orderId, String orderStatus, String paymentStatus) {
        return orderDAO.updateOrderStatus(orderId, orderStatus, paymentStatus);
    }
    @Override
    public boolean deleteOrder(int orderId) {
        return orderDAO.deleteOrder(orderId);
    }

    @Override
    public boolean updateOrder(int orderId, String orderStatus, String paymentStatus) {
        return orderDAO.updateOrder(orderId, orderStatus, paymentStatus);
    }

}

