package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
        public static void main(String[] args) throws Exception {
            String url = "jdbc:postgresql://localhost:5432/smartbank";
            try (Connection c = DriverManager.getConnection(url, "smartbank_app", "smartbank123");
                 Statement s = c.createStatement();
                 ResultSet r = s.executeQuery("SELECT count(*) FROM users")) {
                r.next();
                System.out.println("Connexion OK - utilisateurs : " + r.getInt(1));
            }
        }
    }
