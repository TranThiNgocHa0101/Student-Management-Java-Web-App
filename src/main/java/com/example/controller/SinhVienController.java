package com.example.controller;

import java.sql.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.entity.*;
import com.example.service.*;
import com.example.dto.SinhVienTotNghiepDTO;

@Controller
@RequestMapping("/")
public class SinhVienController {

    @Autowired private SinhVienService sinhVienService;
    @Autowired private NganhService nganhService;
    @Autowired private TruongService truongService;
    @Autowired private TotNghiepService totNghiepService;
    @Autowired private CongViecService congViecService;

    // ========== SINH VIÊN ==========


    @GetMapping
    public String listSinhVien(Model model) {
//        List<SinhVien> ds = sinhVienService.getAll();
//        model.addAttribute("dsSinhVien", ds);
    	List<SinhVienTotNghiepDTO> ds = sinhVienService.getAllDTO();
    	model.addAttribute("dsSinhVien", ds);

        return "sinhvien-list";
    }

//    @GetMapping
//    public String listSinhVien(Model model) {
//        List<SinhVien> ds = sinhVienService.getAllWithDetails();
//        model.addAttribute("dsSinhVien", ds);
//        return "sinhvien-list";
//    }


//    @GetMapping("/them")
//    public String formThemSV(Model model) {
//        model.addAttribute("sinhvien", new SinhVien());
//        model.addAttribute("dsNganh", nganhService.getAll()); // danh sách ngành cho dropdown
//        model.addAttribute("dsTruong", truongService.findAll()); // danh sách trường cho dropdown
//        return "sinhvien-form";
//    }

    //thêm dữ liệu của 2 bảng 1 lúc
    @GetMapping("/them")
    public String formNhap(Model model) {
        model.addAttribute("dto", new SinhVienTotNghiepDTO());
        model.addAttribute("dsTruong", truongService.findAll());
        model.addAttribute("dsNganh", nganhService.getAll());
        return "sinhvien-form";
    }




//
//    @PostMapping("/luu")
//    public String luuSV(@ModelAttribute SinhVien sv) {
//        sinhVienService.save(sv);
//        return "redirect:/";
//    }

    //Lưu 2 bảng d=cùng 1 lúc
//    @PostMapping("/luu")
//    public String luu(@ModelAttribute("dto") SinhVienTotNghiepDTO dto) {
//        // 1. Lưu sinh viên
//        SinhVien sv = new SinhVien();
//        sv.setSoCMND(dto.getSoCMND());
//        sv.setHoTen(dto.getHoTen());
//        sv.setEmail(dto.getEmail());
//        sv.setSoDT(dto.getSoDT());
//        sv.setDiaChi(dto.getDiaChi());
//        sinhVienService.save(sv);
//
//        // 2. Lưu tốt nghiệp
//        TotNghiep tn = new TotNghiep();
//        tn.setId(new TotNghiepId(dto.getSoCMND(), dto.getMaTruong(), dto.getMaNganh()));
//        tn.setHeTN(dto.getHeTN());
//        tn.setNgayTN(dto.getNgayTN());
//        tn.setLoaiTN(dto.getLoaiTN());
//        totNghiepService.save(tn);
//
//        return "redirect:/";
//    }
    @PostMapping("/luu")
    public String luu(@ModelAttribute("dto") SinhVienTotNghiepDTO dto,
                      @RequestParam(required = false) String isEdit,
                      Model model) {

        boolean dangSua = "true".equalsIgnoreCase(isEdit);

        SinhVien svCu = sinhVienService.findById(dto.getSoCMND());

        // Nếu đang thêm mới mà CMND đã tồn tại thì báo lỗi
        if (!dangSua && svCu != null) {
            model.addAttribute("dto", dto);
            model.addAttribute("dsTruong", truongService.findAll());
            model.addAttribute("dsNganh", nganhService.getAll());
            model.addAttribute("error", "Số CMND này đã tồn tại.");
            return "sinhvien-form";
        }

        // Tạo đối tượng sinh viên
        SinhVien sv = new SinhVien();
        sv.setSoCMND(dto.getSoCMND());
        sv.setHoTen(dto.getHoTen());
        sv.setEmail(dto.getEmail());
        sv.setSoDT(dto.getSoDT());
        sv.setDiaChi(dto.getDiaChi());

        // Thêm hoặc cập nhật sinh viên
        if (dangSua) {
            sinhVienService.update(sv);
        } else {
            sinhVienService.save(sv);
        }

        // Tạo đối tượng tốt nghiệp
        TotNghiep tn = new TotNghiep();
        tn.setId(new TotNghiepId(dto.getSoCMND(), dto.getMaTruong(), dto.getMaNganh()));
        tn.setHeTN(dto.getHeTN());
        tn.setNgayTN(dto.getNgayTN());
        tn.setLoaiTN(dto.getLoaiTN());

        // Thêm hoặc cập nhật tốt nghiệp
        TotNghiep tnCu = totNghiepService.findById(tn.getId());
        if (tnCu != null) {
            totNghiepService.update(tn);
        } else {
            totNghiepService.save(tn);
        }

        return "redirect:/";
    }


    @GetMapping("/xoa")
    public String xoaSV(@RequestParam String soCMND,
                        @RequestParam String maTruong,
                        @RequestParam String maNganh) {
        // Xóa tốt nghiệp trước
        totNghiepService.delete(new TotNghiepId(soCMND, maTruong, maNganh));

        // Xóa sinh viên
        sinhVienService.delete(soCMND);

        return "redirect:/";
    }


//
//    @GetMapping("/xoa/{soCMND}")
//    public String xoaSV(@PathVariable String soCMND) {
//        sinhVienService.delete(soCMND);
//        return "redirect:/";
//    }
//
//    @GetMapping("/sua/{soCMND}")
//    public String suaSV(@PathVariable String soCMND, Model model) {
//        SinhVien sv = sinhVienService.findById(soCMND);
//        model.addAttribute("sinhvien", sv);
//        model.addAttribute("dsNganh", nganhService.getAll());
//        model.addAttribute("dsTruong", truongService.findAll());
//        return "sinhvien-form";
//    }

    @GetMapping("/sua/{soCMND}")
    public String suaSV(@PathVariable String soCMND, Model model) {
        SinhVien sv = sinhVienService.findById(soCMND);
        TotNghiep tn = totNghiepService.findBySoCMND(soCMND); // bạn cần viết hàm này trong TotNghiepService

        SinhVienTotNghiepDTO dto = new SinhVienTotNghiepDTO();
        dto.setSoCMND(sv.getSoCMND());
        dto.setHoTen(sv.getHoTen());
        dto.setEmail(sv.getEmail());
        dto.setSoDT(sv.getSoDT());
        dto.setDiaChi(sv.getDiaChi());

        if (tn != null) {
            dto.setHeTN(tn.getHeTN());
            dto.setNgayTN(tn.getNgayTN());
            dto.setLoaiTN(tn.getLoaiTN());
            dto.setMaTruong(tn.getId().getMaTruong());
            dto.setMaNganh(tn.getId().getMaNganh());
        }

        model.addAttribute("dto", dto);
        model.addAttribute("dsNganh", nganhService.getAll());
        model.addAttribute("dsTruong", truongService.findAll());
        model.addAttribute("isEdit", true); // báo hiệu đây là sửa
        return "sinhvien-form";
    }

    // ========== TRƯỜNG ==========

    @GetMapping("/truong")
    public String listTruong(Model model) {
        model.addAttribute("dsTruong", truongService.findAll());
        return "truong-list";
    }

    @GetMapping("/truong/them")
    public String formThemTruong(Model model) {
        model.addAttribute("truong", new Truong());
        return "truong-form";
    }

    @PostMapping("/truong/luu")
    public String luuTruong(@ModelAttribute Truong t, @RequestParam(required = false) String isEdit, Model model) {
        boolean dangSua = "true".equalsIgnoreCase(isEdit);

        if (!dangSua && truongService.findById(t.getMaTruong()) != null) {
            model.addAttribute("truong", t);
            model.addAttribute("error", "Mã trường đã tồn tại.");
            return "truong-form";
        }

        if (dangSua) {
            truongService.update(t); // giả sử bạn có hàm update
        } else {
            truongService.save(t);
        }

        return "redirect:/truong";
    }


    @GetMapping("/truong/sua/{maTruong}")
    public String suaTruong(@PathVariable String maTruong, Model model) {
        model.addAttribute("truong", truongService.findById(maTruong));
        return "truong-form";
    }

    @GetMapping("/truong/xoa/{maTruong}")
    public String xoaTruong(@PathVariable String maTruong) {
        truongService.delete(maTruong);
        return "redirect:/truong";
    }

    // ========== TỐT NGHIỆP ==========

    @GetMapping("/totnghiep")
    public String listTN(Model model) {
        model.addAttribute("dsTotNghiep", totNghiepService.findAll());
        return "totnghiep-list";
    }

    @GetMapping("/totnghiep/them")
    public String formThemTN(Model model) {
        model.addAttribute("totnghiep", new TotNghiep());
        model.addAttribute("dsTruong", truongService.findAll());
        model.addAttribute("dsNganh", nganhService.getAll());
        return "totnghiep-form";
    }

    @PostMapping("/totnghiep/luu")
    public String luuTN(@ModelAttribute TotNghiep tn) {
        totNghiepService.save(tn);
        return "redirect:/totnghiep";
    }

    @GetMapping("/totnghiep/sua")
    public String suaTN(@RequestParam String soCMND,
                        @RequestParam String maTruong,
                        @RequestParam String maNganh,
                        Model model) {
        TotNghiepId id = new TotNghiepId(soCMND, maTruong, maNganh);
        model.addAttribute("totnghiep", totNghiepService.findById(id));
        model.addAttribute("dsTruong", truongService.findAll());
        model.addAttribute("dsNganh", nganhService.getAll());
        return "totnghiep-form";
    }

    @GetMapping("/totnghiep/xoa")
    public String xoaTN(@RequestParam String soCMND,
                        @RequestParam String maTruong,
                        @RequestParam String maNganh) {
        totNghiepService.delete(new TotNghiepId(soCMND, maTruong, maNganh));
        return "redirect:/totnghiep";
    }

    // ========== CÔNG VIỆC ==========

    @GetMapping("/congviec")
    public String listCV(Model model) {
        model.addAttribute("dsCongViec", congViecService.findAll());
        return "congviec-list";
    }

    @GetMapping("/congviec/them")
    public String formThemCV(Model model) {
        model.addAttribute("congviec", new CongViec());
        model.addAttribute("dsSinhVien", sinhVienService.findAll()); // lấy danh sách sinh viên
        return "congviec-form";
    }


    @PostMapping("/congviec/luu")
    public String luuCV(@ModelAttribute CongViec cv,
                        @RequestParam(required = false) String isEdit,
                        Model model) {
        boolean dangSua = "true".equalsIgnoreCase(isEdit);
        CongViecId id = new CongViecId(cv.getSoCMND(), cv.getNgayVaoCongTy());

        // Kiểm tra tồn tại nếu đang thêm mới
        if (!dangSua && congViecService.findById(id) != null) {
            model.addAttribute("congviec", cv);
            model.addAttribute("dsSinhVien", sinhVienService.findAll());
            model.addAttribute("dsNganh", nganhService.findAll());
            model.addAttribute("error", "Công việc với số CMND và ngày vào công ty này đã tồn tại.");
            return "congviec-form";
        }

        if (dangSua) {
            congViecService.update(cv);
        } else {
            congViecService.save(cv);
        }

        return "redirect:/congviec";
    }


    @GetMapping("/congviec/sua")
    public String suaCV(@RequestParam String soCMND,
                        @RequestParam Date ngayVaoCongTy,
                        Model model) {
        CongViecId id = new CongViecId(soCMND, ngayVaoCongTy);
        model.addAttribute("congviec", congViecService.findById(id));
        model.addAttribute("dsSinhVien", sinhVienService.findAll()); // lấy danh sách sinh viên
        model.addAttribute("isEdit", true); // gán để sử dụng trong form
        return "congviec-form";
    }

    @GetMapping("/congviec/xoa")
    public String xoaCV(@RequestParam String soCMND,
                        @RequestParam Date ngayVaoCongTy) {
        congViecService.delete(new CongViecId(soCMND, ngayVaoCongTy));
        return "redirect:/congviec";
    }


    //=============Tìm Kiếm thông tin sv cơ bản ===============

    @GetMapping("/timkiem/sinhvien")
    public String formTimKiemSinhVien(Model model) {
        model.addAttribute("keyword", "");
        model.addAttribute("dsSinhVien", null);
        return "timkiem-sinhvien";
    }

    @PostMapping("/timkiem/sinhvien")
    public String xuLyTimKiemSinhVien(@RequestParam String keyword, Model model) {
        List<SinhVien> dsSinhVien = sinhVienService.timKiemThongTinCoBan(keyword);
        model.addAttribute("dsSinhVien", dsSinhVien);
        model.addAttribute("keyword", keyword);
        return "timkiem-sinhvien";
    }



    //===========Tìm kiếm việc làm ==============
    @GetMapping("/timkiem/vieclam")
    public String formTimKiemViecLam(Model model) {
        model.addAttribute("keyword", "");
        model.addAttribute("dsKetQua", null);
        return "timkiem-vieclam";
    }

    @PostMapping("/timkiem/vieclam")
    public String xuLyTimKiemViecLam(@RequestParam String keyword, Model model) {
        List<SinhVienTotNghiepDTO> ketQua = sinhVienService.timKiemTotNghiepVaViecLam(keyword);
        model.addAttribute("dsKetQua", ketQua);
        model.addAttribute("keyword", keyword);
        return "timkiem-vieclam";
    }

    @GetMapping("/index")
    public String index() {
        return "index";
    }


}
