/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import database.JDBCUtil;
import model.Phieu;
import model.PhieuNhap;

import java.sql.Connection;
import java.sql.Timestamp;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


public class PhieuNhapDAO implements DAOInterface<PhieuNhap> {

    public static PhieuNhapDAO getInstance() {
        return new PhieuNhapDAO();
    }

    @Override
    public int insert(PhieuNhap t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "insert into phieunhap (maPhieuNhap, thoiGianTao, nguoiTao, maNhaCungCap, tongTien) values (?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaPhieu());
            pst.setTimestamp(2, t.getThoiGianTao());
            pst.setString(3, t.getNguoiTao());
            pst.setString(4, t.getNhaCungCap());
            pst.setDouble(5, t.getTongTien());
            ketQua = pst.executeUpdate();
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int update(PhieuNhap t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "update phieunhap set maPhieuNhap=?, thoiGianTao=?, nguoiTao=?, maNhaCungCap=?, tongTien = ? where maPhieuNhap=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaPhieu());
            pst.setTimestamp(2, t.getThoiGianTao());
            pst.setString(3, t.getNguoiTao());
            pst.setString(4, t.getNhaCungCap());
            pst.setDouble(5, t.getTongTien());
            pst.setString(6, t.getMaPhieu());
            ketQua = pst.executeUpdate();
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public int delete(PhieuNhap t) {
        int ketQua = 0;
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "delete from phieunhap where maPhieuNhap=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t.getMaPhieu());
            ketQua = pst.executeUpdate();
            JDBCUtil.closeConnection(con);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public ArrayList<PhieuNhap> selectAll() {
        ArrayList<PhieuNhap> ketQua = new ArrayList<PhieuNhap>();
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "select * from phieunhap order by thoiGianTao desc";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                String maPhieuNhap = rs.getString("maPhieuNhap");
                Timestamp thoiGianTao = rs.getTimestamp("thoiGianTao");
                String nguoiTao = rs.getString("nguoiTao");
                String maNhaCungCap = rs.getString("maNhaCungCap");
                double tongTien = rs.getDouble("tongTien");
                PhieuNhap p = new PhieuNhap(maNhaCungCap, maPhieuNhap, thoiGianTao, nguoiTao, ChiTietPhieuNhapDAO.getInstance().selectAll(maPhieuNhap), tongTien);
                ketQua.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    @Override
    public PhieuNhap selectById(String t) {
        PhieuNhap ketQua = null;
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "select * from phieunhap where maPhieuNhap=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, t);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                String maPhieuNhap = rs.getString("maPhieuNhap");
                Timestamp thoiGianTao = rs.getTimestamp("thoiGianTao");
                String nguoiTao = rs.getString("nguoiTao");
                String maNhaCungCap = rs.getString("maNhaCungCap");
                double tongTien = rs.getDouble("tongTien");
                ketQua = new PhieuNhap(maNhaCungCap, maPhieuNhap, thoiGianTao, nguoiTao, ChiTietPhieuNhapDAO.getInstance().selectAll(maPhieuNhap), tongTien);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    public ArrayList<Phieu> selectAllAccount(String acc) {
        ArrayList<Phieu> ketQua = new ArrayList<Phieu>();
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "select maPhieuNhap, thoiGianTao, nguoiTao, tongTien from phieunhap where nguoiTao = ? UNION ALL select maPhieuXuat, thoiGianTao, nguoiTao, tongTien from phieuxuat where nguoiTao = ? order by thoiGianTao desc";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, acc);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                String maPhieuNhap = rs.getString("maPhieuNhap");
                Timestamp thoiGianTao = rs.getTimestamp("thoiGianTao");
                String nguoiTao = rs.getString("nguoiTao");
                double tongTien = rs.getDouble("tongTien");
                Phieu p = new Phieu(maPhieuNhap, thoiGianTao, nguoiTao, ChiTietPhieuNhapDAO.getInstance().selectAll(maPhieuNhap), tongTien);
                ketQua.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }

    public ArrayList<Phieu> selectAllP() {
        ArrayList<Phieu> ketQua = new ArrayList<Phieu>();
        try {
            Connection con = JDBCUtil.getConnection();
            String sql = "select maPhieuNhap, thoiGianTao, nguoiTao, tongTien from phieunhap UNION ALL select maPhieuXuat, thoiGianTao, nguoiTao, tongTien from phieuxuat order by thoiGianTao desc";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                String maPhieuNhap = rs.getString("maPhieuNhap");
                Timestamp thoiGianTao = rs.getTimestamp("thoiGianTao");
                String nguoiTao = rs.getString("nguoiTao");
                double tongTien = rs.getDouble("tongTien");
                Phieu p = new Phieu(maPhieuNhap, thoiGianTao, nguoiTao, ChiTietPhieuNhapDAO.getInstance().selectAll(maPhieuNhap), tongTien);
                ketQua.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ketQua;
    }

}
