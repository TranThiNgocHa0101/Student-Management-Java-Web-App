package com.example.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dto.SinhVienTotNghiepDTO;
import com.example.entity.CongViec;
import com.example.entity.SinhVien;
import com.example.entity.TotNghiep;
import com.example.repository.SinhVienRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class SinhVienService {

    @Autowired
    private SinhVienRepository repo;

    @Autowired
    private TotNghiepService totNghiepService;

    @Autowired
    private TruongService truongService;

    @Autowired
    private NganhService nganhService;

    @Autowired
    private CongViecService congViecService;


    public void save(SinhVien sv) {
        repo.save(sv);
    }

    public List<SinhVien> getAll() {
        return repo.findAll();
    }

    public void update(SinhVien sv) {
        repo.update(sv);
    }

    public void delete(String soCMND) {
        repo.delete(soCMND);
    }

    public SinhVien findById(String soCMND) {
        return repo.findById(soCMND);
    }

    // Lấy tất cả sinh viên dạng DTO có thông tin tốt nghiệp
    public List<SinhVienTotNghiepDTO> getAllDTO() {
        List<SinhVien> sinhViens = repo.findAll();
        List<TotNghiep> totNghieps = totNghiepService.findAll();
        List<SinhVienTotNghiepDTO> dtos = new ArrayList<>();

        for (SinhVien sv : sinhViens) {
            // Tìm thông tin tốt nghiệp tương ứng
            TotNghiep tn = totNghieps.stream()
                    .filter(t -> t.getId().getSoCMND().equals(sv.getSoCMND()))
                    .findFirst().orElse(null);

            SinhVienTotNghiepDTO dto = new SinhVienTotNghiepDTO();
            dto.setSoCMND(sv.getSoCMND());
            dto.setHoTen(sv.getHoTen());
            dto.setEmail(sv.getEmail());
            dto.setSoDT(sv.getSoDT());
            dto.setDiaChi(sv.getDiaChi());

            if (tn != null) {
                String maTruong = tn.getId().getMaTruong();
                String maNganh = tn.getId().getMaNganh();

                dto.setMaTruong(maTruong);
                dto.setMaNganh(maNganh);
                dto.setHeTN(tn.getHeTN());
                dto.setNgayTN(tn.getNgayTN());
                dto.setLoaiTN(tn.getLoaiTN());
                dto.setTenTruong(truongService.findById(maTruong).getTenTruong());
                dto.setTenNganh(nganhService.findById(maNganh).getTenNganh());
            }

            dtos.add(dto);
        }

        return dtos;
    }

    //    // Tìm kiếm sinh viên theo thông tin cơ bản
    public List<SinhVien> timKiemThongTinCoBan(String keyword) {
        List<SinhVien> all = repo.findAll();
        List<SinhVien> ketQua = new ArrayList<>();
        for (SinhVien sv : all) {
            if (sv.getSoCMND().contains(keyword) ||
                    sv.getHoTen().toLowerCase().contains(keyword.toLowerCase()) ||
                    sv.getEmail().toLowerCase().contains(keyword.toLowerCase()) ||
                    sv.getSoDT().contains(keyword) ||
                    sv.getDiaChi().toLowerCase().contains(keyword.toLowerCase())) {
                ketQua.add(sv);
            }
        }
        return ketQua;
    }

    // tìm kiếm tốt nghiệp và việc làm
    public List<SinhVienTotNghiepDTO> timKiemTotNghiepVaViecLam(String keyword) {
        List<SinhVien> sinhViens = repo.findAll();
        List<TotNghiep> totNghieps = totNghiepService.findAll();
        List<CongViec> congViecs = congViecService.findAll();

        List<SinhVienTotNghiepDTO> ketQua = new ArrayList<>();

        for (SinhVien sv : sinhViens) {
            if (!sv.getHoTen().toLowerCase().contains(keyword.toLowerCase()) &&
                    !sv.getSoCMND().contains(keyword)) continue;

            SinhVienTotNghiepDTO dto = new SinhVienTotNghiepDTO();
            dto.setSoCMND(sv.getSoCMND());
            dto.setHoTen(sv.getHoTen());

            // Tốt nghiệp
            for (TotNghiep tn : totNghieps) {
                if (tn.getId().getSoCMND().equals(sv.getSoCMND())) {
                    dto.setMaTruong(tn.getId().getMaTruong());
                    dto.setMaNganh(tn.getId().getMaNganh());
                    break;
                }
            }

            // Việc làm (lấy bản ghi công việc đầu tiên)
            for (CongViec cv : congViecs) {
                if (cv.getSoCMND().equals(sv.getSoCMND())) {
                    dto.setMaNganhCongTy(cv.getMaNganh());
                    dto.setTenCongTy(cv.getTenCongTy());
                    dto.setThoiGianLamViec(cv.getThoiGianLamViec());
                    break;
                }
            }

            ketQua.add(dto);
        }

        return ketQua;
    }

    public List<SinhVien> findAll() {
        return repo.findAll();
    }




}
