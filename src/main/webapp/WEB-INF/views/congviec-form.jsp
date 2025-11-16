<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Thêm/Sửa Công việc</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet" />
</head>
<body class="container mt-5">
	<h2>Thông tin Công Việc</h2>
	<form action="${pageContext.request.contextPath}/congviec/luu"
		method="post">
		<input type="hidden" name="isEdit"
			value="${not empty congviec.soCMND}" />

		<!-- Dropdown chọn số CMND từ danh sách sinh viên -->
		<div class=" row mb-3">
			<div class="col-md-6">
				<label for="soCMND">Sinh viên:</label>
				 <select id="soCMND"
					name="soCMND" required>
					<option value="">-- Chọn sinh viên --</option>
					<c:forEach items="${dsSinhVien}" var="sv">
						<option value="${sv.soCMND}"
							<c:if test="${congviec.soCMND == sv.soCMND}">selected</c:if>>
							${sv.soCMND} - ${sv.hoTen}</option>
					</c:forEach>
				</select>

				<c:if test="${congviec.soCMND != null}">
					<input type="hidden" name="soCMND" value="${congviec.soCMND}" />
				</c:if>
			</div>
		</div>

		<div class="mb-3">
			<label>Ngày Vào Công Ty</label> <input type="date"
				name="ngayVaoCongTy" class="form-control"
				value="${congviec.ngayVaoCongTy != null ? congviec.ngayVaoCongTy.toLocalDate().toString() : ''}" />
		</div>

		<div class="mb-3">
			<label for="maNganh">Ngành</label> <select name="maNganh"
				id="maNganh" class="form-control" required>
				<option value="">-- Chọn ngành --</option>
				<c:forEach var="ng" items="${dsNganh}">
					<option value="${ng.maNganh}"
						<c:if test="${congviec.maNganh == ng.maNganh}">selected</c:if>>
						${ng.maNganh} - ${ng.tenNganh}</option>
				</c:forEach>
			</select>
		</div>



		<div class="mb-3">
			<label>Tên Công Việc</label> <input type="text" name="tenCongViec"
				class="form-control" value="${congviec.tenCongViec}" />
		</div>

		<div class="mb-3">
			<label>Tên Công Ty</label> <input type="text" name="tenCongTy"
				class="form-control" value="${congviec.tenCongTy}" />
		</div>

		<div class="mb-3">
			<label>Địa Chỉ Công Ty</label> <input type="text" name="diaChiCongTy"
				class="form-control" value="${congviec.diaChiCongTy}" />
		</div>

		<div class="mb-3">
			<label>Thời Gian Làm Việc</label> <input type="date"
				name="thoiGianLamViec" class="form-control"
				value="${congviec.thoiGianLamViec != null ? congviec.thoiGianLamViec.toLocalDate().toString() : ''}" />
		</div>

		<button type="submit" class="btn btn-primary">Lưu</button>
		<a href="${pageContext.request.contextPath}/congviec"
			class="btn btn-secondary">Hủy</a>
	</form>

	<script>
    function onSinhVienChange() {
        var maSinhVien = document.getElementById("sinhvien").value;

        fetch('/DeMau2023/sinhvien-nganh?maSinhVien=' + maSinhVien)
            .then(response => response.json())
            .then(data => {
                document.getElementById("nganh").value = data.maNganh;
            })
            .catch(error => {
                console.error("Lỗi khi lấy ngành:", error);
            });
    }
</script>

</body>
</html>
