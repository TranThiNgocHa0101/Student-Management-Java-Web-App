package com.example.entity;

import java.sql.Date;

import jakarta.persistence.*;

@Entity
@IdClass(CongViecId.class)
@Table(name = "CONG_VIEC")
public class CongViec {

    @Id
    @Column(name = "SoCMND")
    private String soCMND;

    @Id
    @Column(name = "NgayVaoCongTy")
    private Date  ngayVaoCongTy;

    @Column(name = "MaNganh")
    private String maNganh;

    @Column(name = "TenCongViec")
    private String tenCongViec;

    @Column(name = "TenCongTy")
    private String tenCongTy;

    @Column(name = "DiaChiCongTy")
    private String diaChiCongTy;

    @Column(name = "ThoiGianLamViec")
    private Date thoiGianLamViec;

    public CongViec() {}
    
	public CongViec(String soCMND, Date  ngayVaoCongTy, String maNganh, String tenCongViec, String tenCongTy,
			String diaChiCongTy, Date thoiGianLamViec) {
		this.soCMND = soCMND;
		this.ngayVaoCongTy = ngayVaoCongTy;
		this.maNganh = maNganh;
		this.tenCongViec = tenCongViec;
		this.tenCongTy = tenCongTy;
		this.diaChiCongTy = diaChiCongTy;
		this.thoiGianLamViec = thoiGianLamViec;
	}

	public String getSoCMND() {
		return soCMND;
	}

	public void setSoCMND(String soCMND) {
		this.soCMND = soCMND;
	}

	public Date  getNgayVaoCongTy() {
		return ngayVaoCongTy;
	}

	public void setNgayVaoCongTy(Date  ngayVaoCongTy) {
		this.ngayVaoCongTy = ngayVaoCongTy;
	}

	public String getMaNganh() {
		return maNganh;
	}

	public void setMaNganh(String maNganh) {
		this.maNganh = maNganh;
	}

	public String getTenCongViec() {
		return tenCongViec;
	}

	public void setTenCongViec(String tenCongViec) {
		this.tenCongViec = tenCongViec;
	}

	public String getTenCongTy() {
		return tenCongTy;
	}

	public void setTenCongTy(String tenCongTy) {
		this.tenCongTy = tenCongTy;
	}

	public String getDiaChiCongTy() {
		return diaChiCongTy;
	}

	public void setDiaChiCongTy(String diaChiCongTy) {
		this.diaChiCongTy = diaChiCongTy;
	}

	public Date getThoiGianLamViec() {
		return thoiGianLamViec;
	}

	public void setThoiGianLamViec(Date thoiGianLamViec) {
		this.thoiGianLamViec = thoiGianLamViec;
	}

   
}
