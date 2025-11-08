<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - GiftShop</title>
    <style>
        body { font-family: Arial; background: #e9e9e9; }
        form { width: 350px; margin: 100px auto; background: white; padding: 20px; border-radius: 10px; }
        h2 { text-align: center; color: #333; }
        input { width: 100%; padding: 10px; margin: 8px 0; }
        button { width: 100%; padding: 10px; background: #28a745; color: white; border: none; border-radius: 5px; }
        button:hover { background: #218838; }
        .error { color: red; text-align: center; }
    </style>
</head>
<body>
    <form action="login" method="post">
        <h2>Login</h2>
        <div class="error">${error}</div>

        <input type="email" name="email" placeholder="Email" required>
        <input type="password" name="password" placeholder="Password" required>

        <button type="submit">Login</button>

        <p style="text-align:center;">New user? <a href="register.jsp">Create an account</a></p>
    </form>
</body>
</html>
