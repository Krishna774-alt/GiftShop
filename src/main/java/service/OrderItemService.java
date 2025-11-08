package service;

import model.OrderItem;
import java.util.List;

public interface OrderItemService {
    boolean addOrderItem(OrderItem item);
    List<OrderItem> getItemsByOrderId(int orderId);
}
