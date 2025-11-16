package com.example.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "sinhvien")
public class SinhVien {
	
	@Id
	private String soCMND;
	private String hoTen;
	private String email;
	private String soDT;
	private String diaChi;
	
	public SinhVien() {}
	
	public SinhVien(String soCMND, String hoTen, String email, String soDT, String diaChi) {
		this.soCMND = soCMND;
		this.hoTen  = hoTen;
		this.email  = email;
		this.soDT   = soDT;
		this.diaChi = diaChi;
	}

	public String getSoCMND() {
		return soCMND;
	}

	public void setSoCMND(String soCMND) {
		this.soCMND = soCMND;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSoDT() {
		return soDT;
	}

	public void setSoDT(String soDT) {
		this.soDT = soDT;
	}

	public String getDiaChi() {
		return diaChi;
	}

	public void setDiaChi(String diaChi) {
		this.diaChi = diaChi;
	}

//	@Override
//	public String toString() {
//		return "SinhVien [soCMND=" + soCMND + ", hoTen=" + hoTen + ", email=" + email + ", soDT=" + soDT + ", diaChi="
//				+ diaChi + ", getSoCMND()=" + getSoCMND() + ", getHoTen()=" + getHoTen() + ", getEmail()=" + getEmail()
//				+ ", getSoDT()=" + getSoDT() + ", getDiaChi()=" + getDiaChi() + ", getClass()=" + getClass()
//				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
//	}
	
	//các trường khác 
//	@Transient
//	private List<TotNghiep> totNghieps;
//
//	@Transient
//	private List<CongViec> congViecs;
//
//	@Transient
//	private List<Nganh> nganhs;
//
//	@Transient
//	private List<Truong> truongs;
//
//	public List<TotNghiep> getTotNghieps() {
//	    return totNghieps;
//	}
//
//	public List<CongViec> getCongViecs() {
//	    return congViecs;
//	}
//
//
//	public List<Nganh> getNganhs() {
//	    return nganhs;
//	}
//
//	public List<Truong> getTruongs() {
//	    return truongs;
//	}
//
//	public void setTotNghieps(List<TotNghiep> totNghieps2) {
//		this.totNghieps = totNghieps;
//		
//	}
//
//	public void setCongViecs(List<CongViec> congviecs2) {
//		  this.congViecs = congViecs;
//		
//	}
//
//	public void setNganhs(List<Nganh> nganhs2) {
//		  this.nganhs = nganhs;
//		
//	}
//
//	public void setTruongs(List<Truong> truongs2) {
//	    this.truongs = truongs;
//	}

}
