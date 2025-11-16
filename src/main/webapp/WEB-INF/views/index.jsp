<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Trang chính - Quản lý Sinh viên</title>

    <!-- Bootstrap local -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css">

    <!-- Bootstrap Icons local -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/icons/bootstrap-icons.css">

    <style>
        body {
            background-color: #121212;
            color: #ffffff;
        }
        .card {
            background-color: #1f1f1f;
            border: 1px solid #333;
        }
        .card:hover {
            transform: scale(1.02);
            transition: 0.3s;
            border-color: #0d6efd;
        }
        .bi {
            font-size: 2rem;
        }
    </style>
</head>
<body>
<div class="container mt-5">
    <h1 class="text-center mb-5"><i class="bi bi-house-door-fill"></i> Trang chính hệ thống quản lý sinh viên</h1>

    <div class="row row-cols-1 row-cols-md-2 g-4">
        <div class="col">
            <div class="card text-center text-white h-100 p-4">
                <i class="bi bi-person-plus-fill mb-3 text-success"></i>
                <h5 class="card-title">Thêm sinh viên</h5>
                <a href="${pageContext.request.contextPath}/them" class="btn btn-success mt-3">
                    <i class="bi bi-plus-circle"></i> Thêm
                </a>
            </div>
        </div>

        <div class="col">
            <div class="card text-center text-white h-100 p-4">
                <i class="bi bi-search mb-3 text-info"></i>
                <h5 class="card-title">Tìm kiếm sinh viên</h5>
                <a href="${pageContext.request.contextPath}/timkiem/sinhvien" class="btn btn-info mt-3">
                    <i class="bi bi-search"></i> Tìm sinh viên
                </a>
            </div>
        </div>

        <div class="col">
            <div class="card text-center text-white h-100 p-4">
                <i class="bi bi-briefcase-fill mb-3 text-warning"></i>
                <h5 class="card-title">Tìm tốt nghiệp & việc làm</h5>
                <a href="${pageContext.request.contextPath}/timkiem/vieclam" class="btn btn-warning mt-3">
                    <i class="bi bi-search"></i> Tìm việc
                </a>
            </div>
        </div>

        <div class="col">
            <div class="card text-center text-white h-100 p-4">
                <i class="bi bi-building mb-3 text-primary"></i>
                <h5 class="card-title">Quản lý trường, ngành</h5>
                <a href="${pageContext.request.contextPath}/truong" class="btn btn-primary mt-3">
                    <i class="bi bi-building-add"></i> Trường
                </a>
                <a href="${pageContext.request.contextPath}/congviec" class="btn btn-outline-light mt-2">
                    <i class="bi bi-tools"></i> Công việc
                </a>
            </div>
        </div>
    </div>
</div>
</body>
</html>
