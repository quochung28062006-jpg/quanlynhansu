/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.LopHoc;

public class LopHocDAO {
    public List<LopHoc> getAll() {
        List<LopHoc> list = new ArrayList<>();
        String sql = "SELECT MaLop, TenLop, KhoaHoc, MaGVChuNhiem FROM LopHoc";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new LopHoc(
                    rs.getString("MaLop"),
                    rs.getString("TenLop"),
                    rs.getString("KhoaHoc"),
                    rs.getString("MaGVChuNhiem")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}