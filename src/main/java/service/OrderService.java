package service;

import java.util.List;
import model.Order;
import model.CartItem;

public interface OrderService {
    boolean placeOrder(Order order, List<CartItem> cart); // ✅ updated method

    Order getOrderById(int id);
    List<Order> getOrdersByUserId(int userId);
    List<Order> getAllOrders();
    boolean updateOrderStatus(int orderId, String orderStatus, String paymentStatus);
    boolean deleteOrder(int orderId);
    boolean updateOrder(int orderId, String orderStatus, String paymentStatus);

}


