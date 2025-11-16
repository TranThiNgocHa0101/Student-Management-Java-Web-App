<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Danh sách Sinh viên</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <!-- Bootstrap local -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css">

    <!-- Bootstrap Icons local -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/icons/bootstrap-icons.css">
    <style>
        .truncate {
            max-width: 180px;
            white-space: nowrap;
            overflow: hidden;
            text-overflow: ellipsis;
        }
    </style>
</head>
<body>
<form action="/timkiem/sinhvien" method="post">
    <input type="text" name="keyword" placeholder="Nhập từ khóa tìm kiếm" required>
    <button type="submit">Tìm kiếm</button>
</form>
<div class="container mt-5">
    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="mb-0">Danh sách Sinh viên</h2>
        <a class="btn btn-success" href="${pageContext.request.contextPath}/them">+ Thêm sinh viên</a>
    </div>

    <div class="table-responsive">
        <table class="table table-bordered table-hover align-middle">
            <thead class="table-dark text-center">
            <tr>
                <th scope="col">CMND</th>
                <th scope="col">Họ tên</th>
                <th scope="col">Email</th>
                <th scope="col">SĐT</th>
                <th scope="col">Địa chỉ</th>
                  <th scope="col">Mã Trường</th>
                    <th scope="col">Mã Ngành</th>
                <th scope="col">Hành động</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="sv" items="${dsSinhVien}">
                <tr>
                    <td class="text-center">${sv.soCMND}</td>
                    <td class="truncate" title="${sv.hoTen}">${sv.hoTen}</td>
                    <td class="truncate" title="${sv.email}">${sv.email}</td>
                    <td class="text-center">${sv.soDT}</td>
                    <td class="truncate" title="${sv.diaChi}">${sv.diaChi}</td>
                       <td class="text-center">${sv.tenTruong}</td>
                    <td class="text-center">${sv.tenNganh}</td>
                    <td class="text-center">
                        <a href="${pageContext.request.contextPath}/sua/${sv.soCMND}" class="btn btn-warning btn-sm mb-1">Sửa</a>
                        <a href="${pageContext.request.contextPath}/xoa?soCMND=${sv.soCMND}&maTruong=${sv.maTruong}&maNganh=${sv.maNganh}"
                           class="btn btn-danger btn-sm mb-1"
                           onclick="return confirm('Bạn có chắc muốn xóa sinh viên ${sv.hoTen}?');">
                            Xóa
                        </a>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
