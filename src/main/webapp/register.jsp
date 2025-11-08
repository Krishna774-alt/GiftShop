<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>User Registration - GiftShop</title>
    <style>
        body { font-family: Arial; background: #f2f2f2; }
        form { width: 400px; margin: 50px auto; background: #fff; padding: 20px; border-radius: 10px; }
        h2 { text-align: center; color: #333; }
        input, select { width: 100%; padding: 10px; margin: 8px 0; }
        button { width: 100%; padding: 10px; background: #0078d7; color: #fff; border: none; border-radius: 5px; }
        button:hover { background: #005ea5; cursor: pointer; }
        .message { color: green; text-align: center; }
        .error { color: red; text-align: center; }
    </style>
</head>
<body>
    <form action="register" method="post">
        <h2>Create Account</h2>

        <div class="message">${message}</div>
        <div class="error">${error}</div>

        <input type="text" name="fullName" placeholder="Full Name" required>
        <input type="email" name="email" placeholder="Email" required>
        <input type="password" name="password" placeholder="Password" required>
        <input type="text" name="phone" placeholder="Phone Number" required>
        <input type="text" name="address" placeholder="Address" required>
        <input type="text" name="city" placeholder="City" required>
        <input type="text" name="state" placeholder="State" required>
        <input type="text" name="pincode" placeholder="Pincode" required>

        <button type="submit">Register</button>

        <p style="text-align:center;">Already registered? <a href="login.jsp">Login here</a></p>
    </form>
</body>
</html>
