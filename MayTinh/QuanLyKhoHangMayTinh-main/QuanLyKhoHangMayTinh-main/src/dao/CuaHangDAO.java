/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import database.JDBCUtil;
import model.CuaHang;

import java.util.ArrayList;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

/**
 *
 * @author duong
 */
public class CuaHangDAO implements DAOInterface<CuaHang> {
    
    public static CuaHangDAO getInstance() {
        return new CuaHangDAO();
    }
    
    @Override
    public int insert(CuaHang t) {
        int ketQua = 0;
        try {
            java.sql.Connection con = JDBCUtil.getConnection();
            String sql = "insert into cuahang (maCuaHang, tenCuaHang, Sdt, diaChi) values (?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaCuaHang());
            pst.setString(2, t.getTenCuaHang());
            pst.setString(3, t.getSdt());
            pst.setString(4, t.getDiaChi());
            ketQua = pst.executeUpdate();
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Không thêm được cửa hàng " + t.getMaCuaHang(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int update(CuaHang t) {
        int ketQua = 0;
        try {
            java.sql.Connection con = JDBCUtil.getConnection();
            String sql = "update cuahang set maCuaHang=?, tenCuaHang=?, Sdt=?, diaChi=? where maCuaHang=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaCuaHang());
            pst.setString(2, t.getTenCuaHang());
            pst.setString(3, t.getSdt());
            pst.setString(4, t.getDiaChi());
            pst.setString(5, t.getMaCuaHang());
            ketQua = pst.executeUpdate();
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;

    }

    @Override
    public int delete(CuaHang t) {
        int ketQua = 0;
        try {
            java.sql.Connection con = JDBCUtil.getConnection();
            String sql = "delete from cuahang where maCuaHang=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaCuaHang());
            ketQua = pst.executeUpdate();
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public ArrayList<CuaHang> selectAll() {
        ArrayList<CuaHang> ketQua = new ArrayList<CuaHang>();
        try {
            java.sql.Connection con = JDBCUtil.getConnection();
            String sql = "select * from cuahang";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                String maCuaHang = rs.getString("maCuaHang");
                String tenCuaHang = rs.getString("tenCuaHang");
                String sdt = rs.getString("Sdt");
                String diaChi = rs.getString("diaChi");
                CuaHang ncc = new CuaHang(maCuaHang, tenCuaHang, sdt, diaChi);
                ketQua.add(ncc);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public CuaHang selectById(String t) {
        CuaHang ketQua = null;
        try {
            java.sql.Connection con = JDBCUtil.getConnection();
            String sql = "select * from cuahang where maCuaHang=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                String maCuaHang = rs.getString("maCuaHang");
                String tenCuaHang = rs.getString("tenCuaHang");
                String sdt = rs.getString("Sdt");
                String diaChi = rs.getString("diaChi");
                ketQua = new CuaHang(maCuaHang, tenCuaHang, sdt, diaChi);
            }
        } catch (Exception e) {
            // TODO: handle exception
            e.printStackTrace();
        }
        return ketQua;
    }
}
