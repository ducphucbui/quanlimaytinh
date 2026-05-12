/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Objects;

/**
 *
 * @author duong
 */
public class CuaHang {
    private String maCuaHang;
    private String tenCuaHang;
    private String sdt;
    private String diaChi;

    public CuaHang() {
    }

    public CuaHang(String maCuaHang, String tenCuaHang, String sdt, String diaChi) {
        this.maCuaHang = maCuaHang;
        this.tenCuaHang = tenCuaHang;
        this.sdt = sdt;
        this.diaChi = diaChi;
    }

    public String getMaCuaHang() {
        return maCuaHang;
    }

    public void setMaCuaHang(String maCuaHang) {
        this.maCuaHang = maCuaHang;
    }

    public String getTenCuaHang() {
        return tenCuaHang;
    }

    public void setTenCuaHang(String tenCuaHang) {
        this.tenCuaHang = tenCuaHang;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }
    
    @Override
    public int hashCode() {
        int hash = 3;
        hash = 29 * hash + Objects.hashCode(this.maCuaHang);
        hash = 29 * hash + Objects.hashCode(this.tenCuaHang);
        hash = 29 * hash + Objects.hashCode(this.sdt);
        hash = 29 * hash + Objects.hashCode(this.diaChi);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final CuaHang other = (CuaHang) obj;
        if (!Objects.equals(this.maCuaHang, other.maCuaHang)) {
            return false;
        }
        if (!Objects.equals(this.tenCuaHang, other.tenCuaHang)) {
            return false;
        }
        if (!Objects.equals(this.sdt, other.sdt)) {
            return false;
        }
        return Objects.equals(this.diaChi, other.diaChi);
    }
    
    @Override
    public String toString() {
        return "CuaHang{" + "maCuaHang=" + maCuaHang + ", tenCuaHang=" + tenCuaHang + ", sdt=" + sdt + ", diaChi=" + diaChi + '}';
    }
}
