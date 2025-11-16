package com.example.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class TotNghiepId implements Serializable {

    @Column(name = "SoCMND")
    private String soCMND;

    @Column(name = "MaTruong")
    private String maTruong;

    @Column(name = "MaNganh")
    private String maNganh;

    public TotNghiepId() {}

    public TotNghiepId(String soCMND, String maTruong, String maNganh) {
        this.soCMND = soCMND;
        this.maTruong = maTruong;
        this.maNganh = maNganh;
    }

    // Getters, Setters, equals, hashCode

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TotNghiepId)) return false;
        TotNghiepId that = (TotNghiepId) o;
        return Objects.equals(soCMND, that.soCMND) &&
               Objects.equals(maTruong, that.maTruong) &&
               Objects.equals(maNganh, that.maNganh);
    }

    @Override
    public int hashCode() {
        return Objects.hash(soCMND, maTruong, maNganh);
    }

	public String getSoCMND() {
		return soCMND;
	}

	public void setSoCMND(String soCMND) {
		this.soCMND = soCMND;
	}

	public String getMaTruong() {
		return maTruong;
	}

	public void setMaTruong(String maTruong) {
		this.maTruong = maTruong;
	}

	public String getMaNganh() {
		return maNganh;
	}

	public void setMaNganh(String maNganh) {
		this.maNganh = maNganh;
	}

 
}
