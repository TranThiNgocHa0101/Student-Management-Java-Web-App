package com.example.dto;

import java.time.LocalDate;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

public class SinhVienTotNghiepDTO {
    // Sinh viên
    private String soCMND;
    private String hoTen;
    private String email;
    private String soDT;
    private String diaChi;

    // Tốt nghiệp
    private String maTruong;
    private String maNganh;
    private String heTN;
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate ngayTN;
    private String loaiTN;

    //Trường và ngành
    private String tenTruong;
    private String tenNganh;
    private String maNganhCongTy;
    private String tenCongTy;
    private Date thoiGianLamViec;
    
    
    
    // Getters và Setters
    public String getSoCMND() { return soCMND; }
    public void setSoCMND(String soCMND) { this.soCMND = soCMND; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSoDT() { return soDT; }
    public void setSoDT(String soDT) { this.soDT = soDT; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }

    public String getMaTruong() { return maTruong; }
    public void setMaTruong(String maTruong) { this.maTruong = maTruong; }

    public String getMaNganh() { return maNganh; }
    public void setMaNganh(String maNganh) { this.maNganh = maNganh; }

    public String getHeTN() { return heTN; }
    public void setHeTN(String heTN) { this.heTN = heTN; }

    public LocalDate getNgayTN() { return ngayTN; }
    public void setNgayTN(LocalDate ngayTN) { this.ngayTN = ngayTN; }

    public String getLoaiTN() { return loaiTN; }
    public void setLoaiTN(String loaiTN) { this.loaiTN = loaiTN; }
    
    public String getTenTruong() { return tenTruong; }
    public void setTenTruong(String tenTruong) { this.tenTruong = tenTruong; }

    public String getTenNganh() { return tenNganh; }
    public void setTenNganh(String tenNganh) { this.tenNganh = tenNganh; }
    

public String getMaNganhCongTy() { return maNganhCongTy; }
public void setMaNganhCongTy(String maNganhCongTy) { this.maNganhCongTy = maNganhCongTy; }

public String getTenCongTy() { return tenCongTy; }
public void setTenCongTy(String tenCongTy) { this.tenCongTy = tenCongTy; }

public Date getThoiGianLamViec() { return thoiGianLamViec; }
public void setThoiGianLamViec(Date thoiGianLamViec) { this.thoiGianLamViec = thoiGianLamViec; }
}
