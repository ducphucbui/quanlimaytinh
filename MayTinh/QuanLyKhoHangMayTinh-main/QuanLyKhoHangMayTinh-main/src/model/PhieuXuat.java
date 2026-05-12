/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Objects;

/**
 *
 * @author duong
 */
public class PhieuXuat extends Phieu{

    private String cuaHang;
    
    public PhieuXuat() {
    }

    public PhieuXuat(String cuaHang, String maPhieu, Timestamp thoiGianTao, String nguoiTao, double tongTien) {
        super(maPhieu, thoiGianTao, nguoiTao, tongTien);
        this.cuaHang = cuaHang;
    }

    public PhieuXuat(String cuaHang, String maPhieu, Timestamp thoiGianTao, String nguoiTao, ArrayList<ChiTietPhieu> CTPhieu, double tongTien) {
        super(maPhieu, thoiGianTao, nguoiTao, CTPhieu, tongTien);
        this.cuaHang = cuaHang;
    }

    public PhieuXuat(String maPhieu, Timestamp sqlTimestamp, String text, ArrayList<ChiTietPhieu> CTPhieu, double tinhTongTien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public String getCuaHang() {
        return cuaHang;
    }

    public void setCuaHang(String cuaHang) {
        this.cuaHang = cuaHang;
    }
    
    @Override
    public String toString() {
        return "PhieuXuat{" + "cuaHang=" + cuaHang + " maPhieu"+ this.getMaPhieu()+'}';
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(cuaHang, getMaPhieu(), Double.doubleToLongBits(getTongTien()));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PhieuXuat other = (PhieuXuat) obj;
        return Objects.equals(cuaHang, other.cuaHang)
            && Objects.equals(getMaPhieu(), other.getMaPhieu())
            && Double.doubleToLongBits(getTongTien())
                == Double.doubleToLongBits(other.getTongTien());
    }
    
}
