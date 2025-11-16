<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Danh sách Trường</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="container mt-5">
    <h2>Danh sách Trường</h2>
    <a class="btn btn-success mb-3" href="truong/them">Thêm Trường</a>
    <table class="table table-bordered">
        <thead class="table-dark">
            <tr>
                <th>Mã Trường</th>
                <th>Tên Trường</th>
                <th>Địa chỉ</th>
                <th>SĐT</th>
                <th>Hành động</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="t" items="${dsTruong}">
                <tr>
                    <td>${t.maTruong}</td>
                    <td>${t.tenTruong}</td>
                    <td>${t.diaChi}</td>
                    <td>${t.soDT}</td>
                    <td>
                        <a class="btn btn-warning btn-sm" href="truong/sua/${t.maTruong}">Sửa</a>
                        <a class="btn btn-danger btn-sm" href="truong/xoa/${t.maTruong}" onclick="return confirm('Xóa trường?')">Xóa</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
