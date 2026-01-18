<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Đăng ký tài khoản</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
        }
        .register-form {
            width: 320px;
            margin: 60px auto;
            padding: 20px;
            background: #fff;
            border-radius: 8px;
        }
        .register-form h2 {
            text-align: center;
        }
        .register-form label {
            display: block;
            margin-top: 10px;
        }
        .register-form input,
        .register-form select {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
        }
        .register-form button {
            margin-top: 15px;
            width: 100%;
            padding: 10px;
            background: #007bff;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }
        .error {
            color: red;
            text-align: center;
            margin-top: 10px;
        }
    </style>
</head>
<body>

<form class="register-form" action="register" method="post">
    <input type="hidden" name="action" value="register">
    <h2>Đăng ký</h2>

    <label>User ID</label>
    <input type="text" name="userID" required>

    <label>Họ và tên</label>
    <input type="text" name="fullName" required>

    <label>Mật khẩu</label>
    <input type="password" name="password" required>

    <label>Vai trò</label>
    <select name="roleID" required>
        <option value="">-- Chọn vai trò --</option>
        <option value="QL">Quản lý</option>
        <option value="NV">Nhân viên</option>
    </select>

    <button type="submit">Đăng ký</button>

    <%-- Hiển thị lỗi nếu có --%>
    <%
        String error = (String) request.getAttribute("ERROR_MESSAGE");
        if (error != null) {
    %>
    <div class="error"><%= error %></div>
    <%
        }
    %>
</form>

</body>
</html>
