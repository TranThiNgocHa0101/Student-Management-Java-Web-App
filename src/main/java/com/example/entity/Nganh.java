package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "nganh")
public class Nganh {

	@Id
	private String maNganh;
	private String tenNganh;
	private String loaiNganh;
	
	public Nganh() {}

	public Nganh(String maNganh, String tenNganh, String loaiNganh) {
		
		this.maNganh = maNganh;
		this.tenNganh = tenNganh;
		this.loaiNganh = loaiNganh;
	}

	public String getMaNganh() {
		return maNganh;
	}

	public void setMaNganh(String maNganh) {
		this.maNganh = maNganh;
	}

	public String getTenNganh() {
		return tenNganh;
	}

	public void setTenNganh(String tenNganh) {
		this.tenNganh = tenNganh;
	}

	public String getLoaiNganh() {
		return loaiNganh;
	}

	public void setLoaiNganh(String loaiNganh) {
		this.loaiNganh = loaiNganh;
	}

	@Override
	public String toString() {
		return maNganh + "-" + tenNganh;
	}
	
	
}
