/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import controller.ExponentialSmoothing;
import controller.LinearRegression;
import database.JDBCUtil;
import model.ThongKeProduct;

import java.util.ArrayList;
import java.sql.*;

/**
 *
 * @author duong
 */
public class DSSDAO {

    public static DSSDAO getInstance() {
        return new DSSDAO();
    }

    public ArrayList<ThongKeProduct> getTonKho() {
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

    // Phương thức để phân tích tồn kho: sản phẩm có tồn kho thấp (<10)
    public ArrayList<ThongKeProduct> getTonKhoThap() {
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
                    + "JOIN maytinh ON t1.maMay = maytinh.maMay\n"
                    + "WHERE (slNhap - slXuat) < 10";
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

    // Phương thức dự đoán tồn kho sau số tháng nhất định với thuật toán chỉ định
    public ArrayList<ThongKeProduct> getDuDoanTonKho(int soThang, String algorithm) {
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
                int tonKhoHienTai = slNhap - slXuat;

                double xuatDuDoan = 0;
                if ("Trung bình đơn giản".equals(algorithm)) {
                    double trungBinhXuatThang = slXuat / 12.0;
                    xuatDuDoan = trungBinhXuatThang * soThang;
                } else if ("Hồi quy tuyến tính".equals(algorithm)) {
                    // Giả định dữ liệu lịch sử 12 tháng với xu hướng tuyến tính
                    double[] x = new double[12];
                    double[] y = new double[12];
                    double base = slXuat / 12.0;
                    for (int i = 0; i < 12; i++) {
                        x[i] = i + 1; // tháng 1 to 12
                        y[i] = base * (1 + 0.05 * (i - 5.5)); // giả định xu hướng tăng dần
                    }
                    LinearRegression lr = new LinearRegression(x, y);
                    for (int i = 1; i <= soThang; i++) {
                        xuatDuDoan += lr.predict(12 + i); // dự đoán tháng 13,14,...
                    }
                } else if ("Exponential Smoothing".equals(algorithm)) {
                    // Giả định dữ liệu lịch sử 12 tháng
                    double[] y = new double[12];
                    double base = slXuat / 12.0;
                    for (int i = 0; i < 12; i++) {
                        y[i] = base * (1 + 0.05 * (i - 5.5));
                    }
                    ExponentialSmoothing es = new ExponentialSmoothing(y, 0.3); // alpha = 0.3
                    double forecastValue = es.forecast(1);
                    xuatDuDoan = forecastValue * soThang; // giả định forecast giống cho mỗi tháng
                }

                int tonKhoDuDoan = (int) (tonKhoHienTai - xuatDuDoan);

                ThongKeProduct p = new ThongKeProduct(maMay, tenMay, tonKhoHienTai, tonKhoDuDoan);
                ketQua.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }
}