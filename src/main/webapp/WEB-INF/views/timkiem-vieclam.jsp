<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Tìm kiếm tốt nghiệp & việc làm</title>

    <!-- Bootstrap CSS local -->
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
    <h2 class="text-center mb-4"><i class="bi bi-briefcase-fill"></i> Tìm kiếm thông tin tốt nghiệp & việc làm</h2>

    <form method="post" action="${pageContext.request.contextPath}/timkiem/vieclam" class="row g-3 justify-content-center">
        <div class="col-md-6">
            <div class="input-group">
                <span class="input-group-text bg-secondary text-white"><i class="bi bi-search"></i></span>
                <input type="text" name="keyword" class="form-control" placeholder="Nhập họ tên hoặc CMND" value="${keyword}">
            </div>
        </div>
        <div class="col-auto">
            <button type="submit" class="btn btn-success"><i class="bi bi-search"></i> Tìm kiếm</button>
        </div>
    </form>

    <c:if test="${not empty dsKetQua}">
        <h4 class="mt-5"><i class="bi bi-list-check"></i> Kết quả tìm kiếm:</h4>
        <table class="table table-bordered table-hover table-dark mt-3 text-center">
            <thead class="table-light text-dark">
                <tr>
                    <th><i class="bi bi-id-card"></i> CMND</th>
                    <th><i class="bi bi-person"></i> Họ tên</th>
                    <th><i class="bi bi-journal-code"></i> Ngành tốt nghiệp</th>
                    <th><i class="bi bi-building"></i> Trường tốt nghiệp</th>
                    <th><i class="bi bi-diagram-3"></i> Ngành công ty</th>
                    <th><i class="bi bi-building-check"></i> Tên công ty</th>
                    <th><i class="bi bi-clock-history"></i> Thời gian làm</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="dto" items="${dsKetQua}">
                    <tr>
                        <td>${dto.soCMND}</td>
                        <td>${dto.hoTen}</td>
                        <td>${dto.maNganh}</td>
                        <td>${dto.maTruong}</td>
                        <td>${dto.maNganhCongTy}</td>
                        <td>${dto.tenCongTy}</td>
                        <td>${dto.thoiGianLamViec}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>

    <c:if test="${dsKetQua != null && dsKetQua.size() == 0}">
        <div class="alert alert-warning mt-4 text-center" role="alert">
            <i class="bi bi-exclamation-circle-fill"></i> Không tìm thấy kết quả phù hợp.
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
