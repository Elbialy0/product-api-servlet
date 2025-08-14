package org.elbialy.productapiservlet.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConnection {
    private static final String DATABASE_URL = "jdbc:h2:mem:test;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Class.forName("org.h2.Driver"); // load driver

        return DriverManager.getConnection(DATABASE_URL,USER,PASSWORD);
    }
    public static void initialize() {
        try (Connection connection = DBConnection.getConnection();
             Statement stmt = connection.createStatement()) {


            String createTableSQL = "CREATE TABLE IF NOT EXISTS product (" +
                    "id BIGINT AUTO_INCREMENT PRIMARY KEY, " +
                    "name VARCHAR(255) NOT NULL, " +
                    "category VARCHAR(255), " +
                    "quantity INT" +
                    ")";
            stmt.execute(createTableSQL);


            var rs = stmt.executeQuery("SELECT COUNT(*) FROM product");
            rs.next();
            int count = rs.getInt(1);

            if (count == 0) {
                stmt.executeUpdate("INSERT INTO product(name, category, quantity) VALUES('Laptop', 'Electronics', 10)");
                stmt.executeUpdate("INSERT INTO product(name, category, quantity) VALUES('Phone', 'Electronics', 20)");
                stmt.executeUpdate("INSERT INTO product(name, category, quantity) VALUES('Table', 'Furniture', 5)");
            }

            System.out.println("Database initialized successfully!");

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

}
