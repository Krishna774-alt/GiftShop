package dao;

import java.util.List;
import model.CartItem;
import model.Order;

public interface OrderDAO {
	boolean addOrder(Order order, List<CartItem> cart);
    Order getOrderById(int id);
    List<Order> getOrdersByUserId(int userId);
    List<Order> getAllOrders();
    boolean updateOrderStatus(int orderId, String orderStatus, String paymentStatus);
    boolean deleteOrder(int orderId);
    boolean updateOrder(int orderId, String orderStatus, String paymentStatus);

}

