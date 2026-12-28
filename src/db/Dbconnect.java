/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package db;

import java.sql.*;
import java.util.Properties;
import java.io.InputStream;
import javax.swing.JOptionPane;

public class Dbconnect {

    public static Connection c;
    public static Statement st;

    static {
        try {
            Properties prop = new Properties();

            InputStream input = Dbconnect.class
                    .getResourceAsStream("/db/db.properties");

            if (input == null) {
                throw new Exception("Database configuration file not found");
            }

            prop.load(input);
            input.close();

            String url = prop.getProperty("db.url");
            String username = prop.getProperty("db.username");
            String password = prop.getProperty("db.password");

            c = DriverManager.getConnection(url, username, password);
            st = c.createStatement();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }
}
