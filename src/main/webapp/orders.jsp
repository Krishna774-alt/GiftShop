<%@ page import="java.util.*, model.Order" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Manage Orders - GiftShop</title>
    <style>
        body { font-family: Arial, sans-serif; background: #fafafa; }
        h2 { text-align:center; color:#0078d7; margin-top:30px; }
        table { width:90%; margin:20px auto; border-collapse:collapse; background:#fff; box-shadow:0 0 8px #ccc; }
        th, td { padding:12px; border:1px solid #ddd; text-align:center; }
        th { background:#0078d7; color:#fff; }
        .btn { padding:6px 10px; border-radius:4px; color:#fff; border:none; cursor:pointer; }
        .edit-btn { background:#28a745; }
        .delete-btn { background:#dc3545; }
    </style>
</head>
<body>
<h2>Orders</h2>

<%
    List<Order> orders = (List<Order>) request.getAttribute("orders");
    Boolean isAdmin = (Boolean) request.getAttribute("isAdmin");
    if (orders == null || orders.isEmpty()) {
%>
    <p style="text-align:center;">No orders found.</p>
<% } else { %>


<!-- ✅ SUCCESS OR FAILURE MESSAGE -->
<c:if test="${not empty sessionScope.message}">
    <div style="background-color: #d4edda; color: #155724; padding: 10px; 
                border-radius: 5px; margin-bottom: 15px; text-align:center;">
        ${sessionScope.message}
    </div>
    <c:remove var="message" scope="session" />
</c:if>


<table>
    <tr>
        <th>Order ID</th>
        <th>User ID</th>
        <th>Total</th>
        <th>Order Status</th>
        <th>Payment Status</th>
        <% if (isAdmin != null && isAdmin) { %>
        <th>Actions</th>
        <% } %>
    </tr>

    <% for (Order o : orders) { %>
    <tr>
        <td><%= o.getOrderId() %></td>
        <td><%= o.getUserId() %></td>
        <td>₹<%= o.getTotalAmount() %></td>
        <td><%= o.getOrderStatus() %></td>
        <td><%= o.getPaymentStatus() %></td>

        <% if (isAdmin != null && isAdmin) { %>
        <td>
       <form action="editOrder" method="post" style="display:inline;">
    <input type="hidden" name="orderId" value="<%= o.getOrderId() %>">

    <select name="orderStatus">
        <option value="Pending" <%= "Pending".equals(o.getOrderStatus()) ? "selected" : "" %>>Pending</option>
        <option value="Processing" <%= "Processing".equals(o.getOrderStatus()) ? "selected" : "" %>>Processing</option>
        <option value="Shipped" <%= "Shipped".equals(o.getOrderStatus()) ? "selected" : "" %>>Shipped</option>
        <option value="Delivered" <%= "Delivered".equals(o.getOrderStatus()) ? "selected" : "" %>>Delivered</option>
    </select>

    <select name="paymentStatus">
        <option value="Unpaid" <%= "Unpaid".equals(o.getPaymentStatus()) ? "selected" : "" %>>Unpaid</option>
        <option value="Paid" <%= "Paid".equals(o.getPaymentStatus()) ? "selected" : "" %>>Paid</option>
    </select>

    <button type="submit" class="btn edit-btn">Update</button>
</form>
       
      <a class="btn delete-btn" href="deleteOrder?id=<%= o.getOrderId() %>" onclick="return confirm('Are you sure you want to delete this order?');">Delete</a>
      </td>
       <% } %>

    </tr>
    <% } %>
</table>

<% } %>
</body>
</html>
