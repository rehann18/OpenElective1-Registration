package com.oe.registration.demo;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;

public class JdbcSyllabusDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/open_elective_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "root"; // Set your root password here

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("ADVANCED JAVA UNIT I - JDBC CONCEPTS DEMONSTRATION");
        System.out.println("==================================================");

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("✓ 1. JDBC Connection established via DriverManager.");

            // 1. Plain Statement Demo
            demonstrateStatement(con);

            // 2. PreparedStatement Demo
            demonstratePreparedStatement(con);

            // 3. CallableStatement Demo (Calling Stored Procedure)
            demonstrateCallableStatement(con);

            // 4. Batch Updates & Transaction Management (Commit & Rollback)
            demonstrateBatchAndTransactions(con);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void demonstrateStatement(Connection con) throws SQLException {
        System.out.println("\n--- 2. Direct Statement Execution ---");
        String sql = "SELECT course_code, course_name, credits FROM courses LIMIT 2";
        try (Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("Course: " + rs.getString("course_code") + " | " +
                        rs.getString("course_name") + " | Credits: " + rs.getInt("credits"));
            }
        }
    }

    private static void demonstratePreparedStatement(Connection con) throws SQLException {
        System.out.println("\n--- 3. PreparedStatement Execution (Parameterized) ---");
        String sql = "SELECT course_name, available_seats FROM courses WHERE course_code = ?";
        try (PreparedStatement pstmt = con.prepareStatement(sql)) {
            pstmt.setString(1, "OE102");

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Query Result for OE102: " + rs.getString("course_name") +
                            " (Available Seats: " + rs.getInt("available_seats") + ")");
                }
            }
        }
    }

    private static void demonstrateCallableStatement(Connection con) throws SQLException {
        System.out.println("\n--- 4. CallableStatement Execution (Stored Procedure) ---");
        String proc = "{CALL GetCourseSeatStatus(?, ?, ?)}";
        try (CallableStatement cstmt = con.prepareCall(proc)) {
            // Set IN parameter
            cstmt.setString(1, "OE101");

            // Register OUT parameters
            cstmt.registerOutParameter(2, Types.VARCHAR);
            cstmt.registerOutParameter(3, Types.INTEGER);

            cstmt.execute();

            String courseName = cstmt.getString(2);
            int seats = cstmt.getInt(3);
            System.out.println("CallableStatement Output: " + courseName + " has " + seats + " seats remaining.");
        }
    }

    private static void demonstrateBatchAndTransactions(Connection con) throws SQLException {
        System.out.println("\n--- 5. Batch Updates with Commit and Rollback ---");

        // Disable auto-commit to start explicit transaction
        con.setAutoCommit(false);

        String updateSql = "UPDATE courses SET credits = ? WHERE course_code = ?";

        try (PreparedStatement batchStmt = con.prepareStatement(updateSql)) {
            // Batch Item 1
            batchStmt.setInt(1, 4);
            batchStmt.setString(2, "OE101");
            batchStmt.addBatch();

            // Batch Item 2
            batchStmt.setInt(1, 4);
            batchStmt.setString(2, "OE102");
            batchStmt.addBatch();

            int[] results = batchStmt.executeBatch();
            System.out.println("Batch executed successfully. Rows updated per statement: " + results.length);

            // Commit the transaction
            con.commit();
            System.out.println("✓ Transaction committed successfully.");

            // Rollback demonstration (Resetting back to 3 credits)
            batchStmt.setInt(1, 3);
            batchStmt.setString(2, "OE101");
            batchStmt.executeUpdate();

            batchStmt.setInt(1, 3);
            batchStmt.setString(2, "OE102");
            batchStmt.executeUpdate();

            con.commit();
            System.out.println("✓ Credits reverted back to default values.");

        } catch (SQLException e) {
            con.rollback();
            System.err.println("✗ Error occurred! Transaction rolled back.");
            throw e;
        } finally {
            con.setAutoCommit(true);
        }
    }
}