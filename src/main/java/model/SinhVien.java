package model;

import java.sql.Date;

public class SinhVien {
    // Khai báo thuộc tính trực tiếp bên trong class (bên ngoài constructor)
    private String maSV;
    private String hoTen;
    private Date ngaySinh;
    private String gioiTinh;
    private String soDienThoai;
    private String email;
    private String maLop;
    private String trangThaiHocTap;

    // Constructor rỗng
    public SinhVien() {
    }

    public SinhVien(String maSV, String hoTen, Date ngaySinh, String gioiTinh, String soDienThoai, String email, String maLop, String trangThaiHocTap) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh;
        this.soDienThoai = soDienThoai;
        this.email = email;
        this.maLop = maLop;
        this.trangThaiHocTap = trangThaiHocTap;
    }

    // Đặt con trỏ ở đây, nhấn Alt + Insert để sinh Constructor đầy đủ và Getter/Setter

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMaLop() {
        return maLop;
    }

    public void setMaLop(String maLop) {
        this.maLop = maLop;
    }

    public String getTrangThaiHocTap() {
        return trangThaiHocTap;
    }

    public void setTrangThaiHocTap(String trangThaiHocTap) {
        this.trangThaiHocTap = trangThaiHocTap;
    }
}