/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class LopHoc {
    private String maLop;
    private String tenLop;
    private String khoaHoc;
    private String maGVChuNhiem;
    // 2 thuộc tính bổ sung để tiện lấy dữ liệu từ view v_LopHoc_SiSo
    private String tenGVChuNhiem;
    private int soSVDangHoc;

    public LopHoc() {
    }

    // Constructor dùng khi Thêm / Sửa trực tiếp vào bảng LopHoc
    public LopHoc(String maLop, String tenLop, String khoaHoc, String maGVChuNhiem) {
        this.maLop = maLop;
        this.tenLop = tenLop;
        this.khoaHoc = khoaHoc;
        this.maGVChuNhiem = maGVChuNhiem;
    }

    // Constructor đầy đủ dùng khi đọc dữ liệu từ view v_LopHoc_SiSo
    public LopHoc(String maLop, String tenLop, String khoaHoc, String maGVChuNhiem, String tenGVChuNhiem, int soSVDangHoc) {
        this.maLop = maLop;
        this.tenLop = tenLop;
        this.khoaHoc = khoaHoc;
        this.maGVChuNhiem = maGVChuNhiem;
        this.tenGVChuNhiem = tenGVChuNhiem;
        this.soSVDangHoc = soSVDangHoc;
    }

    public String getMaLop() {
        return maLop;
    }

    public void setMaLop(String maLop) {
        this.maLop = maLop;
    }

    public String getTenLop() {
        return tenLop;
    }

    public void setTenLop(String tenLop) {
        this.tenLop = tenLop;
    }

    public String getKhoaHoc() {
        return khoaHoc;
    }

    public void setKhoaHoc(String khoaHoc) {
        this.khoaHoc = khoaHoc;
    }

    public String getMaGVChuNhiem() {
        return maGVChuNhiem;
    }

    public void setMaGVChuNhiem(String maGVChuNhiem) {
        this.maGVChuNhiem = maGVChuNhiem;
    }

    public String getTenGVChuNhiem() {
        return tenGVChuNhiem;
    }

    public void setTenGVChuNhiem(String tenGVChuNhiem) {
        this.tenGVChuNhiem = tenGVChuNhiem;
    }

    public int getSoSVDangHoc() {
        return soSVDangHoc;
    }

    public void setSoSVDangHoc(int soSVDangHoc) {
        this.soSVDangHoc = soSVDangHoc;
    }

    // Hiển thị rõ ràng khi đưa vào JComboBox ở form Sinh viên
    @Override
    public String toString() {
        return maLop + " - " + tenLop;
    }
}