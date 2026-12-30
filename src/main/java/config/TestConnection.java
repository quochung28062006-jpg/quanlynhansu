/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;
import java.sql.Connection;
import java.sql.SQLException;
/**
 *
 * @author Admin
 */
public class TestConnection {

    public static void main(String[] args) {

        try (Connection conn = DBConnection.getConnection()) {

            System.out.println("KET NOI SQL SERVER THANH CONG!");

            System.out.println(
                "Database: " + conn.getCatalog()
            );

        } catch (SQLException e) {

            System.out.println("KET NOI THAT BAI!");

            System.out.println(e.getMessage());
        }
    }
}

