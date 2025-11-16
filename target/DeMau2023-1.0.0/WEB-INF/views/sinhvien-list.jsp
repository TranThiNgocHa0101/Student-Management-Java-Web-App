<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Danh Sách Sinh Viên</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="container mt-4">
    <h2 class="mb-3">Danh Sách Sinh Viên</h2>

    <!-- Đường dẫn thêm sinh viên -->
    <a href="${pageContext.request.contextPath}/them" class="btn btn-primary mb-3">+ Thêm Sinh Viên</a>

    <table class="table table-bordered table-hover">
        <thead class="table-light">
            <tr>
                <th>Số CMND</th>
                <th>Họ Tên</th>
                <th>Giới Tính</th>
                <th>Ngày Sinh</th>
                <th>Ngành</th>
                <th>Hành Động</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="sv" items="${dsSinhVien}">
                <tr>
                    <td>${sv.soCMND}</td>
                    <td>${sv.hoTen}</td>
                    <td>${sv.gioiTinh}</td>
                    <td>${sv.ngaySinh}</td>
                    <td>${sv.maNganh}</td>
                    <td>
                        <!-- Đường dẫn sửa/xóa dùng contextPath -->
                        <a class="btn btn-warning btn-sm" href="${pageContext.request.contextPath}/sua/${sv.soCMND}">Sửa</a>
                        <a class="btn btn-danger btn-sm" href="${pageContext.request.contextPath}/xoa/${sv.soCMND}" onclick="return confirm('Xóa sinh viên này?')">Xóa</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</body>
</html>
