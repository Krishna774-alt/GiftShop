package serviceimpl;

import service.OrderItemService;
import dao.OrderItemDAO;
import daoimpl.OrderItemDAOImpl;
import model.OrderItem;
import java.util.List;

public class OrderItemServiceImpl implements OrderItemService {

    private OrderItemDAO orderItemDAO = new OrderItemDAOImpl();

    @Override
    public boolean addOrderItem(OrderItem item) {
        return orderItemDAO.addOrderItem(item);
    }

    @Override
    public List<OrderItem> getItemsByOrderId(int orderId) {
        return orderItemDAO.getItemsByOrderId(orderId);
    }
}

