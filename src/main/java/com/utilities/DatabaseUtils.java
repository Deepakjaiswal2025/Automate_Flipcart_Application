package com.utilities;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseUtils {

    public static String fetchOTP(String dbUrl, String user, String pass, String mobile) {

        String otp = "";

        try {

            Connection con = DriverManager.getConnection(dbUrl, user, pass);

            Statement stmt = con.createStatement();

            String query = "SELECT otp FROM otp_table WHERE mobile_number='"
                    + mobile +
                    "' ORDER BY created_time DESC LIMIT 1";

            ResultSet rs = stmt.executeQuery(query);

            if (rs.next()) {

                otp = rs.getString("otp");
            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return otp;
    }
}