package com.example.entity;

import java.time.LocalDate;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "TOT_NGHIEP")
public class TotNghiep {

    @EmbeddedId
    private TotNghiepId id;

    @Column(name = "HeTN")
    private String heTN;

    @Column(name = "NgayTN")
    private LocalDate ngayTN;

    @Column(name = "LoaiTN")
    private String loaiTN;

    // Getters, Setters, Constructors

    public TotNghiep() {}

    public TotNghiep(TotNghiepId id, String heTN, LocalDate ngayTN, String loaiTN) {
        this.id = id;
        this.heTN = heTN;
        this.ngayTN = ngayTN;
        this.loaiTN = loaiTN;
    }

	public TotNghiepId getId() {
		return id;
	}

	public void setId(TotNghiepId id) {
		this.id = id;
	}

	public String getHeTN() {
		return heTN;
	}

	public void setHeTN(String heTN) {
		this.heTN = heTN;
	}

	public LocalDate getNgayTN() {
		return ngayTN;
	}


	public void setNgayTN(LocalDate ngayTN) {
		this.ngayTN = ngayTN;
	}

	public String getLoaiTN() {
		return loaiTN;
	}

	public void setLoaiTN(String loaiTN) {
		this.loaiTN = loaiTN;
	}

    
}
