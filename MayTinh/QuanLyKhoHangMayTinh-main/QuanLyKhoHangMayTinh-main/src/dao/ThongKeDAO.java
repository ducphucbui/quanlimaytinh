/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import database.JDBCUtil;
import model.ThongKeProduct;

import java.util.ArrayList;
import java.util.Date;
import java.sql.*;

/**
 *
 * @author duong
 */
public class ThongKeDAO {

    public static ThongKeDAO getInstance() {
        return new ThongKeDAO();
    }

    public ArrayList<ThongKeProduct> getThongKe(Date timeStart, Date timeEnd) {
        System.out.println(timeStart);
        System.out.println(timeEnd);

        ArrayList<ThongKeProduct> ketQua = new ArrayList<ThongKeProduct>();
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "SELECT t1.maMay,tenMay,slNhap,slXuat FROM(\n"
                    + "	SELECT maMay, SUM(soLuong) AS slNhap FROM chitietphieunhap \n"
                    + "	JOIN phieunhap ON phieunhap.maPhieuNhap = chitietphieunhap.maPhieuNhap\n"
                    + "	WHERE thoiGianTao BETWEEN ? AND ?"
                    + "	GROUP BY maMay\n"
                    + ") t1 \n"
                    + "JOIN(\n"
                    + "	SELECT maMay, SUM(soLuong) AS slXuat FROM chitietphieuxuat \n"
                    + "	JOIN phieuxuat ON phieuxuat.maPhieuXuat = chitietphieuxuat.maPhieuXuat \n"
                    + "	WHERE thoiGianTao BETWEEN ? AND ?"
                    + "	GROUP BY maMay\n"
                    + ") t2\n"
                    + "ON t1.maMay = t2.maMay\n"
                    + "JOIN maytinh ON t1.maMay = maytinh.maMay";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setTimestamp(1, new Timestamp(timeStart.getTime()));
            pst.setTimestamp(2, new Timestamp(timeEnd.getTime()));
            pst.setTimestamp(3, new Timestamp(timeStart.getTime()));
            pst.setTimestamp(4, new Timestamp(timeEnd.getTime()));

            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                String maMay = rs.getString("maMay");
                String tenMay = rs.getString("tenMay");
                int slNhap = rs.getInt("slNhap");
                int slXuat = rs.getInt("slXuat");
                ThongKeProduct p = new ThongKeProduct(maMay, tenMay, slNhap, slXuat);
                ketQua.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    public ArrayList<ThongKeProduct> getThongKe() {
        ArrayList<ThongKeProduct> ketQua = new ArrayList<ThongKeProduct>();
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "SELECT t1.maMay,tenMay,slNhap,slXuat FROM(\n"
                    + "	SELECT maMay, SUM(soLuong) AS slNhap FROM chitietphieunhap \n"
                    + "	JOIN phieunhap ON phieunhap.maPhieuNhap = chitietphieunhap.maPhieuNhap\n"
                    + "	GROUP BY maMay\n"
                    + ") t1 \n"
                    + "JOIN(\n"
                    + "	SELECT maMay, SUM(soLuong) AS slXuat FROM chitietphieuxuat \n"
                    + "	JOIN phieuxuat ON phieuxuat.maPhieuXuat = chitietphieuxuat.maPhieuXuat \n"
                    + "	GROUP BY maMay\n"
                    + ") t2\n"
                    + "ON t1.maMay = t2.maMay\n"
                    + "JOIN maytinh ON t1.maMay = maytinh.maMay";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                String maMay = rs.getString("maMay");
                String tenMay = rs.getString("tenMay");
                int slNhap = rs.getInt("slNhap");
                int slXuat = rs.getInt("slXuat");
                ThongKeProduct p = new ThongKeProduct(maMay, tenMay, slNhap, slXuat);
                ketQua.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }
}
