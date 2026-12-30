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
import model.Diem;
import model.SinhVien;

public class SinhVienDAO {

    public List<SinhVien> getAll() {
        return timKiem("");
    }
public List<SinhVien> timKiem(String tuKhoa) {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT MaSV, HoTen, NgaySinh, GioiTinh, SoDienThoai, Email, MaLop, TrangThaiHocTap "
                   + "FROM SinhVien "
                   + "WHERE MaSV LIKE ? OR HoTen LIKE ? OR MaLop LIKE ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String key = "%" + tuKhoa + "%";
            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new SinhVien(
                        rs.getString("MaSV"),
                        rs.getString("HoTen"),
                        rs.getDate("NgaySinh"),
                        rs.getString("GioiTinh"),
                        rs.getString("SoDienThoai"),
                        rs.getString("Email"),
                        rs.getString("MaLop"),
                        rs.getString("TrangThaiHocTap")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(SinhVien sv) {
        String sql = "INSERT INTO SinhVien(MaSV, HoTen, NgaySinh, GioiTinh, SoDienThoai, Email, MaLop, TrangThaiHocTap) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sv.getMaSV());
            ps.setString(2, sv.getHoTen());
            ps.setDate(3, sv.getNgaySinh());
            ps.setString(4, sv.getGioiTinh());
            ps.setString(5, sv.getSoDienThoai());
            ps.setString(6, sv.getEmail());
            ps.setString(7, sv.getMaLop());
            ps.setString(8, sv.getTrangThaiHocTap());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(SinhVien sv) {
        String sql = "UPDATE SinhVien SET HoTen=?, NgaySinh=?, GioiTinh=?, SoDienThoai=?, Email=?, MaLop=?, TrangThaiHocTap=? "
                   + "WHERE MaSV=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sv.getHoTen());
            ps.setDate(2, sv.getNgaySinh());
            ps.setString(3, sv.getGioiTinh());
            ps.setString(4, sv.getSoDienThoai());
            ps.setString(5, sv.getEmail());
            ps.setString(6, sv.getMaLop());
            ps.setString(7, sv.getTrangThaiHocTap());
            ps.setString(8, sv.getMaSV());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    

    public boolean delete(String maSV) {
        String sql = "DELETE FROM SinhVien WHERE MaSV=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Lấy bảng điểm chi tiết của 1 sinh viên từ view v_BangDiemChiTiet
    public List<Diem> getBangDiemByMaSV(String maSV) {
        List<Diem> list = new ArrayList<>();
        String sql = "SELECT MaSV, HoTen, MaLop, MaMon, TenMon, SoTinChi, "
                   + "DiemCC, DiemGK, DiemCK, TrangThaiThi, DiemTongKet, DiemChu "
                   + "FROM v_BangDiemChiTiet WHERE MaSV = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maSV);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    double tongKetVal = rs.getDouble("DiemTongKet");
                    Double diemTongKet = rs.wasNull() ? null : tongKetVal;
                    list.add(new Diem(
                        rs.getString("MaSV"),
                        rs.getString("HoTen"),
                        rs.getString("MaLop"),
                        rs.getString("MaMon"),
                        rs.getString("TenMon"),
                        rs.getInt("SoTinChi"),
                        rs.getDouble("DiemCC"),
                        rs.getDouble("DiemGK"),
                        rs.getDouble("DiemCK"),
                        rs.getString("TrangThaiThi"),
                        diemTongKet,
                        rs.getString("DiemChu")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
