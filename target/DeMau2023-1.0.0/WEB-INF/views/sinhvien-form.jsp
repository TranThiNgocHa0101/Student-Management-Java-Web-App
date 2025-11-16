<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Nhập thông tin sinh viên</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <form action="${pageContext.request.contextPath}/sinhvien/luu" method="post" class="bg-white p-4 rounded shadow-sm">
        <h2 class="text-center mb-4">THÔNG TIN CÁ NHÂN</h2>

        <fieldset class="border p-3 mb-4">
            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Số CMND</label>
                    <input name="soCMND" type="text" class="form-control" value="${sinhvien.soCMND}" ${sinhvien.soCMND != null ? 'readonly' : ''} required>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Họ và Tên</label>
                    <input name="hoTen" type="text" class="form-control" value="${sinhvien.hoTen}" required>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Email</label>
                    <input name="email" type="email" class="form-control" value="${sinhvien.email}">
                </div>
                <div class="col-md-6">
                    <label class="form-label">Số điện thoại</label>
                    <input name="soDT" type="text" class="form-control" value="${sinhvien.soDT}">
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label">Địa chỉ</label>
                <input name="diaChi" type="text" class="form-control" value="${sinhvien.diaChi}">
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Giới tính</label>
                    <select name="gioiTinh" class="form-select">
                        <option value="Nam" ${sinhvien.gioiTinh == 'Nam' ? 'selected' : ''}>Nam</option>
                        <option value="Nữ" ${sinhvien.gioiTinh == 'Nữ' ? 'selected' : ''}>Nữ</option>
                    </select>
                </div>
                <div class="col-md-6">
                    <label class="form-label">Ngày Sinh</label>
                    <input name="ngaySinh" type="date" class="form-control" value="${sinhvien.ngaySinh}">
                </div>
            </div>
        </fieldset>

        <h2 class="text-center mb-4">THÔNG TIN TỐT NGHIỆP</h2>
        <fieldset class="border p-3 mb-4">

            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Trường</label>
                    <select name="maTruong" class="form-select" required>
                        <option value="" disabled selected>-- Chọn Trường --</option>
                        <c:forEach var="truong" items="${dsTruong}">
                            <option value="${truong.maTruong}" ${sinhvien.maTruong == truong.maTruong ? 'selected' : ''}>
                                ${truong.tenTruong}
                            </option>
                        </c:forEach>
                    </select>
                </div>

                <div class="col-md-6">
                    <label class="form-label">Ngành</label>
                    <select name="maNganh" class="form-select" required>
                        <option value="" disabled selected>-- Chọn Ngành --</option>
                        <c:forEach var="nganh" items="${dsNganh}">
                            <option value="${nganh.maNganh}" ${sinhvien.maNganh == nganh.maNganh ? 'selected' : ''}>
                                ${nganh.tenNganh}
                            </option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Hệ Tốt Nghiệp</label>
                    <input name="heTotNghiep" type="text" class="form-control" value="${sinhvien.heTotNghiep}">
                </div>
                <div class="col-md-6">
                    <label class="form-label">Ngày Tốt Nghiệp</label>
                    <input name="ngayTotNghiep" type="date" class="form-control" value="${sinhvien.ngayTotNghiep}">
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label">Loại Tốt Nghiệp</label>
                <input name="loaiTotNghiep" type="text" class="form-control" value="${sinhvien.loaiTotNghiep}">
            </div>
        </fieldset>

        <div class="text-center mt-4">
            <button type="submit" class="btn btn-primary px-5">Gửi Thông Tin</button>
            <a href="${pageContext.request.contextPath}/" class="btn btn-secondary px-5">Hủy</a>
        </div>
    </form>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
