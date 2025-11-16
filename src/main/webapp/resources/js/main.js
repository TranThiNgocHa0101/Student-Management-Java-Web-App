// Hàm tìm kiếm theo từ khóa
function search() {
    const keyword = document.getElementById("keyword").value.toLowerCase(); // Lấy từ khóa tìm kiếm
    const rows = document.querySelectorAll("#resultTable .sinhvien"); // Lấy tất cả các dòng trong bảng

    // Lọc các dòng của bảng dựa trên từ khóa
    rows.forEach(row => {
        const ten = row.getAttribute("data-ten").toLowerCase(); // Tên sinh viên
        const congty = row.getAttribute("data-congty").toLowerCase(); // Tên công ty

        // Nếu tên hoặc công ty chứa từ khóa, hiển thị dòng; ngược lại, ẩn dòng
        if (ten.includes(keyword) || congty.includes(keyword)) {
            row.style.display = "";
        } else {
            row.style.display = "none";
        }
    });
}

// Gắn sự kiện để tự động tìm kiếm khi người dùng nhập vào ô tìm kiếm
document.getElementById("keyword").addEventListener("input", search);

//document.addEventListener("DOMContentLoaded", function () {
	document.addEventListener("DOMContentLoaded", function () {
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

	            if (hasError) {
	                e.preventDefault();
	                errorBox.innerHTML = errorMessage;
	                errorBox.style.display = "block";
	                return;
	            }

	            errorBox.style.display = "none"; // nếu hợp lệ thì ẩn box lỗi
	        });
	    }
	});


