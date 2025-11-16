<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Danh sách Công việc</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="container mt-5">
    <h2>Danh sách Công việc</h2>
    <a class="btn btn-success mb-3" href="congviec/them">Thêm Công việc</a>
    <table class="table table-bordered">
        <thead class="table-dark">
        <tr>
            <th>CMND</th>
            <th>Ngày vào</th>
            <th>Ngành</th>
            <th>Công việc</th>
            <th>Công ty</th>
            <th>Địa chỉ CT</th>
            <th>Thời gian</th>
            <th>Hành động</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="cv" items="${dsCongViec}">
            <tr>
                <td>${cv.soCMND}</td>
                <td>${cv.ngayVaoCongTy}</td>
                <td>${cv.maNganh}</td>
                <td>${cv.tenCongViec}</td>
                <td>${cv.tenCongTy}</td>
                <td>${cv.diaChiCongTy}</td>
                <td>${cv.thoiGianLamViec}</td>
                <td>
                    <a class="btn btn-warning btn-sm" href="congviec/sua?soCMND=${cv.soCMND}&ngayVaoCongTy=${cv.ngayVaoCongTy}">Sửa</a>
                    <a class="btn btn-danger btn-sm" href="congviec/xoa?soCMND=${cv.soCMND}&ngayVaoCongTy=${cv.ngayVaoCongTy}" onclick="return confirm('Xóa công việc?')">Xóa</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</body>
</html>
