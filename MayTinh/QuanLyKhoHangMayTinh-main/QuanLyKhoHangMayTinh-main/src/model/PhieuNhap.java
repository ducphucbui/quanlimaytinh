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
public class PhieuNhap extends Phieu {

    private String nhaCungCap;

    public PhieuNhap() {
    }

    public PhieuNhap(String nhaCungCap) {
        this.nhaCungCap = nhaCungCap;
    }

    public PhieuNhap(String nhaCungCap, String maPhieu, Timestamp thoiGianTao, String nguoiTao, ArrayList<ChiTietPhieu> CTPhieu, double tongTien) {
        super(maPhieu, thoiGianTao, nguoiTao, CTPhieu, tongTien);
        this.nhaCungCap = nhaCungCap;
    }


    private PhieuNhap(String maPhieu, Timestamp thoiGianTao, String nguoiTao, ArrayList<ChiTietPhieu> CTPhieu, double tongTien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public String getNhaCungCap() {
        return nhaCungCap;
    }

    public void setNhaCungCap(String nhaCungCap) {
        this.nhaCungCap = nhaCungCap;
    }

    @Override
    public String toString() {
        return "PhieuNhap{" + "nhaCungCap=" + nhaCungCap + " maPhieu"+ this.getMaPhieu()+'}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(nhaCungCap, getMaPhieu(), Double.doubleToLongBits(getTongTien()));
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PhieuNhap other = (PhieuNhap) obj;
        return Objects.equals(nhaCungCap, other.nhaCungCap)
            && Objects.equals(getMaPhieu(), other.getMaPhieu())
            && Double.doubleToLongBits(getTongTien())
                == Double.doubleToLongBits(other.getTongTien());
    }

    

    
}
