/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.CuaHangDAO;
import java.util.ArrayList;
import model.CuaHang;

/**
 *
 * @author duong
 */
public class SearchCuaHang {
    
    
    public static SearchCuaHang getInstance() {
        return new SearchCuaHang();
    }

    public ArrayList<CuaHang> searchTatCa(String text) {
        ArrayList<CuaHang> result = new ArrayList<>();
        ArrayList<CuaHang> armt = CuaHangDAO.getInstance().selectAll();
        for (var ch : armt) {
            if (ch.getMaCuaHang().toLowerCase().contains(text.toLowerCase())
                    || ch.getTenCuaHang().toLowerCase().contains(text.toLowerCase())
                    || ch.getSdt().toLowerCase().contains(text.toLowerCase())
                    || ch.getDiaChi().toLowerCase().contains(text.toLowerCase())) {
                result.add(ch);
            }
        }
        return result;
    }

    public ArrayList<CuaHang> searchTenCH(String text) {
        ArrayList<CuaHang> result = new ArrayList<>();
        ArrayList<CuaHang> armt = CuaHangDAO.getInstance().selectAll();
        for (var ch : armt) {
            if (ch.getTenCuaHang().toLowerCase().contains(text.toLowerCase())) {
                result.add(ch);
            }
        }
        return result;
    }

    public ArrayList<CuaHang> searchMaCH(String text) {
        ArrayList<CuaHang> result = new ArrayList<>();
        ArrayList<CuaHang> armt = CuaHangDAO.getInstance().selectAll();
        for (var ch : armt) {
            if (ch.getMaCuaHang().toLowerCase().contains(text.toLowerCase())) {
                result.add(ch);
            }
        }
        return result;
    }

    public ArrayList<CuaHang> searchDiaChi(String text) {
        ArrayList<CuaHang> result = new ArrayList<>();
        ArrayList<CuaHang> armt = CuaHangDAO.getInstance().selectAll();
        for (var ch : armt) {
            if (ch.getDiaChi().toLowerCase().contains(text.toLowerCase())) {
                result.add(ch);
            }
        }
        return result;
    }

    public ArrayList<CuaHang> searchSdt(String text) {
        ArrayList<CuaHang> result = new ArrayList<>();
        ArrayList<CuaHang> armt = CuaHangDAO.getInstance().selectAll();
        for (var ch : armt) {
            if (ch.getSdt().toLowerCase().contains(text.toLowerCase())) {
                result.add(ch);
            }
        }
        return result;
    }
}
