<%@ page import="model.User" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Profile - GiftShop</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f3f4f6; margin: 0; padding: 0; }
        .container { width: 60%; margin: 50px auto; background: white; padding: 20px; border-radius: 10px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        h2 { text-align: center; color: #0078d7; }
        form { width: 100%; margin-top: 20px; }
        label { display: block; font-weight: bold; margin-top: 10px; }
        input[type="text"], input[type="email"], input[type="password"] {
            width: 100%; padding: 10px; border-radius: 5px; border: 1px solid #ccc;
        }
        button {
            margin-top: 20px; background: #28a745; color: white; padding: 10px 20px;
            border: none; border-radius: 5px; cursor: pointer;
        }
        button:hover { background: #218838; }
        .message {
            text-align: center; margin-bottom: 15px; color: green; font-weight: bold;
        }
    </style>
</head>
<body>

<%
    User user = (User) session.getAttribute("loggedUser");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<div class="container">
    <h2>My Profile</h2>

    <% String message = (String) session.getAttribute("profileMsg");
       if (message != null) { %>
       <div class="message"><%= message %></div>
       <% session.removeAttribute("profileMsg"); } %>

    <form action="updateProfile" method="post">
        <label>Full Name</label>
        <input type="text" name="fullName" value="<%= user.getFullName() %>" required>

        <label>Email</label>
        <input type="email" name="email" value="<%= user.getEmail() %>" readonly>

        <label>Phone</label>
        <input type="text" name="phone" value="<%= user.getPhone() %>">

        <label>Address</label>
        <input type="text" name="address" value="<%= user.getAddress() %>">

        <label>City</label>
        <input type="text" name="city" value="<%= user.getCity() %>">

        <label>State</label>
        <input type="text" name="state" value="<%= user.getState() %>">

        <label>Pincode</label>
        <input type="text" name="pincode" value="<%= user.getPincode() %>">

        <button type="submit">Update Profile</button>
    </form>
</div>

</body>
</html>
