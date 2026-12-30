/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.TaiKhoan;

public class TaiKhoanDAO {
    public TaiKhoan dangNhap(String username, String password) {
        String sql = "SELECT Username, PasswordHash, HoTen, TrangThai "
                   + "FROM TaiKhoan "
                   + "WHERE Username = ? AND PasswordHash = ? AND TrangThai = N'Hoạt động'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new TaiKhoan(
                        rs.getString("Username"),
                        rs.getString("PasswordHash"),
                        rs.getString("HoTen"),
                        rs.getString("TrangThai")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}