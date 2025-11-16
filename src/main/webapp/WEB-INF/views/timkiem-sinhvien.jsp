<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Tìm kiếm sinh viên</title>

    <!-- Bootstrap từ thư mục nội bộ -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css">

    <!-- Bootstrap Icons local -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/icons/bootstrap-icons.css">

    <style>
        body {
            background-color: #121212;
            color: #f0f0f0;
        }

        .table th, .table td {
            vertical-align: middle;
        }

        .table-dark th {
            background-color: #343a40;
        }

        .form-control, .btn {
            border-radius: 0.375rem;
        }
    </style>
</head>
<body>

<div class="container mt-5">
    <h2 class="text-center mb-4"><i class="bi bi-search"></i> Tìm kiếm thông tin cơ bản sinh viên</h2>

    <form method="post" action="${pageContext.request.contextPath}/timkiem/sinhvien" class="row g-3 justify-content-center">
        <div class="col-md-6">
            <div class="input-group">
                <span class="input-group-text bg-secondary text-white"><i class="bi bi-key"></i></span>
                <input type="text" name="keyword" class="form-control" placeholder="Nhập CMND, tên, email..." value="${keyword}">
            </div>
        </div>
        <div class="col-auto">
            <button type="submit" class="btn btn-success"><i class="bi bi-search"></i> Tìm</button>
        </div>
    </form>

    <c:if test="${not empty dsSinhVien}">
        <h4 class="mt-5"><i class="bi bi-card-list"></i> Kết quả tìm kiếm:</h4>
        <table class="table table-bordered table-dark mt-3 text-center">
            <thead>
                <tr>
                    <th><i class="bi bi-person-vcard"></i> CMND</th>
                    <th><i class="bi bi-person"></i> Họ tên</th>
                    <th><i class="bi bi-envelope"></i> Email</th>
                    <th><i class="bi bi-phone"></i> SĐT</th>
                    <th><i class="bi bi-geo-alt"></i> Địa chỉ</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="sv" items="${dsSinhVien}">
                    <tr>
                        <td>${sv.soCMND}</td>
                        <td>${sv.hoTen}</td>
                        <td>${sv.email}</td>
                        <td>${sv.soDT}</td>
                        <td>${sv.diaChi}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>

    <c:if test="${dsSinhVien != null && dsSinhVien.size() == 0}">
        <div class="alert alert-warning mt-4 text-center" role="alert">
            <i class="bi bi-exclamation-triangle-fill"></i> Không tìm thấy sinh viên nào phù hợp với từ khóa.
        </div>
    </c:if>

    <div class="text-center mt-4">
        <a href="${pageContext.request.contextPath}/" class="btn btn-outline-light">
            <i class="bi bi-arrow-left"></i> Quay lại danh sách
        </a>
    </div>
</div>

</body>
</html>
