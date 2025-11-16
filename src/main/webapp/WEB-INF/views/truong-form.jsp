<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Thêm/Sửa Trường</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="container mt-5">
    <h2>Thông tin Trường</h2>
    <form action="${pageContext.request.contextPath}/truong/luu" method="post">
    <input type="hidden" name="isEdit" value="${not empty truong.maTruong}" />
    
        <div class="mb-3">
            <label>Mã Trường</label>
            <input type="text" name="maTruong" class="form-control" value="${truong.maTruong}" ${truong.maTruong != null ? 'readonly' : ''} />
        </div>
        <div class="mb-3">
            <label>Tên Trường</label>
            <input type="text" name="tenTruong" class="form-control" value="${truong.tenTruong}" />
        </div>
        <div class="mb-3">
            <label>Địa chỉ</label>
            <input type="text" name="diaChi" class="form-control" value="${truong.diaChi}" />
        </div>
        <div class="mb-3">
            <label>SĐT</label>
            <input type="text" name="soDT" class="form-control" value="${truong.soDT}" />
        </div>
        <button type="submit" class="btn btn-primary">Lưu</button>
        <a href="${pageContext.request.contextPath}/truong" class="btn btn-secondary">Hủy</a>
    </form>
</body>
</html>

