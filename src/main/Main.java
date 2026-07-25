/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package main;

import db.DBConnection;
import gui.WelcomePage;
import java.sql.Connection;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con != null) {
            System.out.println("Connected to CivicVerse Database!");
        } else {
            System.out.println("Database Connection Failed!");
        }

        SwingUtilities.invokeLater(() -> {
            new WelcomePage().setVisible(true);
        });
    }
}
