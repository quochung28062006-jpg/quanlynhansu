/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class Diem {
    private String maSV;
    private String maMon;
    private double diemCC;
    private double diemGK;
    private double diemCK;
    private String trangThaiThi;
    // Các thuộc tính bổ sung từ view v_BangDiemChiTiet
    private String hoTen;
    private String maLop;
    private String tenMon;
    private int soTinChi;
    private Double diemTongKet; // Dùng Double để nhận được giá trị null khi SV chưa có điểm
    private String diemChu;

    public Diem() {
    }

    // Constructor dùng khi Thêm / Cập nhật điểm vào bảng Diem
    public Diem(String maSV, String maMon, double diemCC, double diemGK, double diemCK, String trangThaiThi) {
        this.maSV = maSV;
        this.maMon = maMon;
        this.diemCC = diemCC;
        this.diemGK = diemGK;
        this.diemCK = diemCK;
        this.trangThaiThi = trangThaiThi;
    }

    // Constructor đầy đủ dùng khi đọc dữ liệu từ view v_BangDiemChiTiet
    public Diem(String maSV, String hoTen, String maLop, String maMon, String tenMon, int soTinChi,
                double diemCC, double diemGK, double diemCK, String trangThaiThi,
                Double diemTongKet, String diemChu) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.maLop = maLop;
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.soTinChi = soTinChi;
        this.diemCC = diemCC;
        this.diemGK = diemGK;
        this.diemCK = diemCK;
        this.trangThaiThi = trangThaiThi;
        this.diemTongKet = diemTongKet;
        this.diemChu = diemChu;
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

    public double getDiemCC() {
        return diemCC;
    }

    public void setDiemCC(double diemCC) {
        this.diemCC = diemCC;
    }

    public double getDiemGK() {
        return diemGK;
    }

    public void setDiemGK(double diemGK) {
        this.diemGK = diemGK;
    }

    public double getDiemCK() {
        return diemCK;
    }

    public void setDiemCK(double diemCK) {
        this.diemCK = diemCK;
    }

    public String getTrangThaiThi() {
        return trangThaiThi;
    }

    public void setTrangThaiThi(String trangThaiThi) {
        this.trangThaiThi = trangThaiThi;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getMaLop() {
        return maLop;
    }

    public void setMaLop(String maLop) {
        this.maLop = maLop;
    }

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }

    public int getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }

    public Double getDiemTongKet() {
        return diemTongKet;
    }

    public void setDiemTongKet(Double diemTongKet) {
        this.diemTongKet = diemTongKet;
    }

    public String getDiemChu() {
        return diemChu;
    }

    public void setDiemChu(String diemChu) {
        this.diemChu = diemChu;
    }
}