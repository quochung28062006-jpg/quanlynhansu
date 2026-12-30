/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Date;

public class DangKyMonHoc {
    private String maSV;
    private String maMon;
    private Date ngayDangKy;

    public DangKyMonHoc() {
    }

    // Constructor dùng khi Thêm đăng ký mới (SQL tự lấy ngày hiện tại GETDATE())
    public DangKyMonHoc(String maSV, String maMon) {
        this.maSV = maSV;
        this.maMon = maMon;
    }

    // Constructor đầy đủ khi đọc dữ liệu từ bảng DangKyMonHoc
    public DangKyMonHoc(String maSV, String maMon, Date ngayDangKy) {
        this.maSV = maSV;
        this.maMon = maMon;
        this.ngayDangKy = ngayDangKy;
    }

    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    public String getMaMon() {
        return maMon;
    }

    public void setMaMon(String maMon) {
        this.maMon = maMon;
    }

    public Date getNgayDangKy() {
        return ngayDangKy;
    }

    public void setNgayDangKy(Date ngayDangKy) {
        this.ngayDangKy = ngayDangKy;
    }
}