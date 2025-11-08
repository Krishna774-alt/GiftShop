<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, model.Product" %>
<!DOCTYPE html>
<html>
<head>
    <title>Products - GiftShop</title>
     <a href="profile.jsp" style="float:right; margin:10px;">👤 My Profile</a>
    <style>
        body { font-family: Arial; background: #fafafa; }
        h2 { text-align: center; margin-top: 20px; }
        .products { display: flex; flex-wrap: wrap; justify-content: center; }
        .card { background: white; width: 250px; margin: 10px; border-radius: 10px; box-shadow: 0 2px 5px #ccc; text-align: center; padding: 15px; }
        .card img { width: 100%; height: 150px; border-radius: 10px; }
        .card h3 { margin: 10px 0; }
        .card button { background: #0078d7; color: white; border: none; padding: 8px 12px; border-radius: 5px; cursor: pointer; }
        .card button:hover { background: #005ea5; }
    </style>
</head>
<body>
    <h2>Available Gifts</h2>

    <div class="products">
        <%
            List<Product> products = (List<Product>) request.getAttribute("products");
            if (products != null) {
                for (Product p : products) {
        %>
            <div class="card">
                <img src="<%= p.getImageUrl() %>" alt="Gift Image">
                <h3><%= p.getProductName() %></h3>
                <p>₹<%= p.getPrice() %></p>
                <form action="cart" method="post">
                       <input type="hidden" name="action" value="add">
                       <input type="hidden" name="productId" value="<%= p.getProductId() %>">
                       <button type="submit">Buy Now</button>
                </form>

            </div>
        <%
                }
            } else {
        %>
            <p style="text-align:center;">No products found.</p>
        <%
            }
        %>
    </div>
    
</body>
</html>
