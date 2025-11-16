<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html>
<head>
<title>${isEdit ? "Chỉnh sửa" : "Thêm mới"}Sinh Viên</title>
<link
	href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css"
	rel="stylesheet" />
<!-- Bootstrap local -->
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/css/bootstrap.min.css">

<!-- Bootstrap Icons local -->
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/resources/icons/bootstrap-icons.css">
</head>
<body>
	<div class="container mt-4 mb-5">

		<h2 class="text-center mb-4">${isEdit ? "Chỉnh sửa" : "Thêm mới"}
			Thông Tin Sinh Viên và Tốt Nghiệp</h2>

		<c:if test="${not empty error}">
			<div class="alert alert-danger">${error}</div>
		</c:if>
		<div id="errorBox" class="alert alert-danger" style="display: none;"></div>

		<!-- Toast thông báo lỗi -->
		<div class="position-fixed top-10 start-50 translate-middle"
			style="z-index: 1055;">

			<div id="errorToast"
				class="toast align-items-center text-bg-danger border-0"
				role="alert" aria-live="assertive" aria-atomic="true">
				<div class="d-flex">
					<div class="toast-body" id="errorToastBody">
						<!-- Nội dung lỗi sẽ được thêm ở đây -->
					</div>
					<button type="button" class="btn-close btn-close-white me-2 m-auto"
						data-bs-dismiss="toast" aria-label="Đóng"></button>
				</div>
			</div>
		</div>

		<form id="sinhvienForm"
			action="${pageContext.request.contextPath}/luu" method="post">
			<input type="hidden" name="isEdit" value="${isEdit eq true}" />

			<!-- PHẦN 1: BẢNG SINH VIÊN -->
			<div class="card shadow-sm mb-4">
				<div class="card-header bg-info text-white fw-bold">Thông tin
					Sinh viên (Bảng SINHVIEN)</div>
				<div class="card-body">
					<div class="mb-3">
						<label class="form-label">Số CMND</label> <input type="text"
							name="soCMND" class="form-control" value="${dto.soCMND}"
							${isEdit ? "readonly" : ""} required />
					</div>

					<div class="mb-3">
						<label class="form-label">Họ tên</label> <input type="text"
							name="hoTen" class="form-control" value="${dto.hoTen}" required />
					</div>

					<div class="mb-3">
						<label class="form-label">Email</label> <input type="email"
							name="email" class="form-control" value="${dto.email}" />
					</div>

					<div class="mb-3">
						<label class="form-label">Số điện thoại</label> <input type="text"
							name="soDT" class="form-control" value="${dto.soDT}" />
					</div>

					<div class="mb-3">
						<label class="form-label">Địa chỉ</label> <input type="text"
							name="diaChi" class="form-control" value="${dto.diaChi}" />
					</div>
				</div>
			</div>

			<!-- PHẦN 2: BẢNG TỐT NGHIỆP -->
			<div class="card shadow-sm mb-4">
				<div class="card-header bg-success text-white fw-bold">Thông
					tin Tốt nghiệp (Bảng TOTNGHIEP)</div>
				<div class="card-body">

					<div class="row mb-3">
                      <div class="col-md-6">
                        <label class="form-label" for="maTruong">Trường</label>
                      <select name="maTruong" class="form-select" required id="maTruong">
                          <option value="" disabled ${dto.maTruong == null ? "selected" : ""}>Chọn trường</option>
                          <c:forEach var="t" items="${dsTruong}">
                              <option value="${t.maTruong}" ${dto.maTruong != null && dto.maTruong.equals(t.maTruong) ? "selected" : ""}>
                                  ${t.tenTruong}
                              </option>
                          </c:forEach>
                          <option value="custom">Khác (nhập tên trường)</option>
                      </select>
                      </div>

                      <div class="col-md-6">
                        <label class="form-label" for="maNganh">Ngành</label>
                      <select name="maNganh" class="form-select" required id="maNganh">
                          <option value="" disabled ${dto.maNganh == null ? "selected" : ""}>Chọn ngành</option>
                          <c:forEach var="n" items="${dsNganh}">
                              <option value="${n.maNganh}" ${dto.maNganh != null && dto.maNganh.equals(n.maNganh) ? "selected" : ""}>
                                  ${n.tenNganh}
                              </option>
                          </c:forEach>
                          <option value="custom">Khác (nhập tên ngành)</option>
                      </select>
                      </div>
                    </div>

					<div class="mb-3">
						<label class="form-label">Hệ tốt nghiệp</label> <input type="text"
							name="heTN" class="form-control" value="${dto.heTN}" />
					</div>

					<div class="mb-3">
						<label class="form-label">Ngày tốt nghiệp</label> <input
							type="date" name="ngayTN" class="form-control"
							value="${dto.ngayTN}" />
					</div>

					<div class="mb-3">
						<label class="form-label">Loại tốt nghiệp</label> <input
							type="text" name="loaiTN" class="form-control"
							value="${dto.loaiTN}" />
					</div>
				</div>
			</div>

			<div class="d-flex justify-content-between">
				<button type="submit" class="btn btn-success">${isEdit ? "Cập nhật" : "Lưu"}</button>
				<a href="${pageContext.request.contextPath}/"
					class="btn btn-secondary">Quay lại</a>
			</div>
		</form>
	</div>
	<script
		src="${pageContext.request.contextPath}/resources/js/bootstrap.bundle.min.js"></script>
	<!-- <script > -->
	<!-- document.addEventListener("DOMContentLoaded", function () {
    const form = document.getElementById("sinhvienForm");

    if (form) {
        form.addEventListener("submit", function (e) {
            const soCMND = document.querySelector("input[name='soCMND']");
            const soDT = document.querySelector("input[name='soDT']");
            const ngayTN = document.querySelector("input[name='ngayTN']");
            const errorBox = document.getElementById("errorBox");

            let hasError = false;
            let errorMessage = "";

            const cmndValue = soCMND.value.trim();
            const sdtValue = soDT.value.trim();
            const ngayTNValue = new Date(ngayTN.value);
            const today = new Date();
            today.setHours(0, 0, 0, 0);

            // Kiểm tra CMND
            const cmndRegex = /^[0-9]{12}$/;
            if (!cmndRegex.test(cmndValue)) {
                errorMessage += "Số CMND/CCCD phải có đúng 12 chữ số và không chứa chữ.<br/>";
                hasError = true;
            }

            // Kiểm tra SĐT
            const sdtRegex = /^0[0-9]{9}$/;
            if (!sdtRegex.test(sdtValue)) {
                errorMessage += "Số điện thoại phải có đúng 10 số và bắt đầu bằng số 0.<br/>";
                hasError = true;
            }

            // Kiểm tra ngày tốt nghiệp
            if (ngayTN.value) {
                ngayTNValue.setMinutes(ngayTNValue.getMinutes() + ngayTNValue.getTimezoneOffset());
                if (ngayTNValue > today) {
                    errorMessage += "Ngày tốt nghiệp không được sau ngày hiện tại.<br/>";
                    hasError = true;
                }
            }

           /*  if (hasError) {
                e.preventDefault();
                errorBox.innerHTML = errorMessage;
                errorBox.style.display = "block";
                return;
            }

            errorBox.style.display = "none"; // nếu hợp lệ thì ẩn box lỗi
        }); */
            if (hasError) {
                e.preventDefault();
                toastBody.innerHTML = errorMessage;
                errorToast.show();
                return;
            }
        });
    }
});
</script> -->
	<script>
		document
				.addEventListener(
						"DOMContentLoaded",
						function() {
							const form = document
									.getElementById("sinhvienForm");

							// Lấy phần tử toast và body
							const toastElement = document
									.getElementById("errorToast");
							const toastBody = document
									.getElementById("errorToastBody");

							// Tạo đối tượng Bootstrap Toast
							const errorToast = new bootstrap.Toast(toastElement);

							if (form) {
								form
										.addEventListener(
												"submit",
												function(e) {
													const soCMND = document
															.querySelector("input[name='soCMND']");
													const soDT = document
															.querySelector("input[name='soDT']");
													const ngayTN = document
															.querySelector("input[name='ngayTN']");

													let hasError = false;
													let errorMessage = "";

													const cmndValue = soCMND.value
															.trim();
													const sdtValue = soDT.value
															.trim();
													const ngayTNValue = new Date(
															ngayTN.value);
													const today = new Date();
													today.setHours(0, 0, 0, 0);

													// Kiểm tra CMND
													const cmndRegex = /^[0-9]{12}$/;
													if (!cmndRegex
															.test(cmndValue)) {
														errorMessage += "Số CMND/CCCD phải có đúng 12 chữ số và không chứa chữ.<br/>";
														hasError = true;
													}

													// Kiểm tra SĐT
													const sdtRegex = /^0[0-9]{9}$/;
													if (!sdtRegex
															.test(sdtValue)) {
														errorMessage += "Số điện thoại phải có đúng 10 số và bắt đầu bằng số 0.<br/>";
														hasError = true;
													}

													// Kiểm tra ngày tốt nghiệp
													if (ngayTN.value) {
														ngayTNValue
																.setMinutes(ngayTNValue
																		.getMinutes()
																		+ ngayTNValue
																				.getTimezoneOffset());
														if (ngayTNValue > today) {
															errorMessage += "Ngày tốt nghiệp không được sau ngày hiện tại.<br/>";
															hasError = true;
														}
													}

													if (hasError) {
														e.preventDefault(); // chặn submit
														toastBody.innerHTML = errorMessage;
														errorToast.show(); // hiện toast
													}
												});
							}
						});
	</script>

</body>
</html>
