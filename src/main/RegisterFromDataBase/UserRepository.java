package main.RegisterFromDataBase;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class UserRepository {

    // Fetch user data from classicmodels database
    public static UserModel getUserFromClassicModels() throws Exception {

        Connection con = DatabaseConnection.getConnection();
        Statement stmt = con.createStatement();

        // Get basic user data from customers table
        ResultSet rs = stmt.executeQuery(
                "SELECT contactFirstName, contactLastName, phone FROM customers LIMIT 1"
        );

        UserModel user = null;

        if (rs.next()) {

            //String firstName = rs.getString("contactFirstName");
            //String lastName  = rs.getString("contactLastName");
        	String firstName = rs.getString("contactFirstName").trim().replaceAll("[^a-zA-Z0-9]", "");
        	String lastName  = rs.getString("contactLastName").trim().replaceAll("[^a-zA-Z0-9]", "");
            String phone     = rs.getString("phone");

            // Generate unique values to avoid duplicate registration errors
            String unique = String.valueOf(System.currentTimeMillis());

            String email = (firstName + "." + lastName + unique + "@test.com").toLowerCase();
            String loginName = (firstName + lastName + unique).toLowerCase();

            // Static password for test account
            String password = "Asd123!@#";

            user = new UserModel(firstName, lastName, email, password, phone, loginName);
        }

        con.close();
        return user;
    }
}