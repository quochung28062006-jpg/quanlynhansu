/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

public class MonHoc {
    private String maMon;
    private String tenMon;
    private int soTinChi;
    private String maGVPhuTrach;
    // 2 thuộc tính bổ sung để tiện lấy dữ liệu từ view v_MonHoc_SiSo
    private String tenGVPhuTrach;
    private int soSVTheoHoc;

    public MonHoc() {
    }

    // Constructor dùng khi Thêm / Sửa trực tiếp vào bảng MonHoc
    public MonHoc(String maMon, String tenMon, int soTinChi, String maGVPhuTrach) {
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.soTinChi = soTinChi;
        this.maGVPhuTrach = maGVPhuTrach;
    }

    // Constructor đầy đủ dùng khi đọc dữ liệu từ view v_MonHoc_SiSo
    public MonHoc(String maMon, String tenMon, int soTinChi, String maGVPhuTrach, String tenGVPhuTrach, int soSVTheoHoc) {
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.soTinChi = soTinChi;
        this.maGVPhuTrach = maGVPhuTrach;
        this.tenGVPhuTrach = tenGVPhuTrach;
        this.soSVTheoHoc = soSVTheoHoc;
    }

    public String getMaMon() {
        return maMon;
    }

    public void setMaMon(String maMon) {
        this.maMon = maMon;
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

    public String getMaGVPhuTrach() {
        return maGVPhuTrach;
    }

    public void setMaGVPhuTrach(String maGVPhuTrach) {
        this.maGVPhuTrach = maGVPhuTrach;
    }

    public String getTenGVPhuTrach() {
        return tenGVPhuTrach;
    }

    public void setTenGVPhuTrach(String tenGVPhuTrach) {
        this.tenGVPhuTrach = tenGVPhuTrach;
    }

    public int getSoSVTheoHoc() {
        return soSVTheoHoc;
    }

    public void setSoSVTheoHoc(int soSVTheoHoc) {
        this.soSVTheoHoc = soSVTheoHoc;
    }

    // Hiển thị rõ ràng khi đưa vào JComboBox ở form Nhập điểm theo môn
    @Override
    public String toString() {
        return maMon + " - " + tenMon;
    }
}