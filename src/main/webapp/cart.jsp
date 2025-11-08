<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.*, model.CartItem" %>

<!DOCTYPE html>
<html>
<head>
    <title>Your Cart - GiftShop</title>
    <style>
        body { font-family: Arial, sans-serif; background: #fafafa; }
        h2 { text-align: center; }
        table { border-collapse: collapse; margin: 20px auto; width: 80%; background: white; }
        th, td { border: 1px solid #ccc; padding: 10px; text-align: center; }
        th { background: #0078d7; color: white; }
        button { background: #0078d7; color: white; border: none; padding: 8px 12px; border-radius: 5px; cursor: pointer; }
        button:hover { background: #005ea5; }
    </style>
</head>
<body>
    <h2>Your Cart</h2>

    <%
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
    %>
        <p style="text-align:center;">Your cart is empty.</p>
    <%
        } else {
            double total = 0;
    %>

        <table>
            <tr>
                <th>Product</th>
                <th>Quantity</th>
                <th>Price</th>
                <th>Subtotal</th>
            </tr>
            <%
                for (CartItem item : cart) {
                    double subtotal = item.getPrice() * item.getQuantity();
                    total += subtotal;
            %>
            <tr>
                <td><%= item.getProductName() %></td>
                <td><%= item.getQuantity() %></td>
                <td>₹<%= item.getPrice() %></td>
                <td>₹<%= subtotal %></td>
            </tr>
            <% } %>
        </table>

        <h3 style="text-align:center;">Total: ₹<%= total %></h3>
        <div style="text-align:center;">
            <form action="placeOrder" method="post">
                <input type="hidden" name="totalAmount" value="<%= total %>">
                <button type="submit">Proceed to Checkout</button>
            </form>
        </div>
    <%
        }
    %>
</body>
</html>
