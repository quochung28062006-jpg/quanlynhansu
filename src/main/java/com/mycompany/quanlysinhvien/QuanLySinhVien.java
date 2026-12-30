/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quanlysinhvien;

import view.Login;
import javax.swing.SwingUtilities;

public class QuanLySinhVien {

    public static void main(String[] args) {
        // Mở thẳng form Đăng nhập khi chạy dự án
        SwingUtilities.invokeLater(() -> {
            Login loginForm = new Login();
            loginForm.setVisible(true);
        });
    }
}