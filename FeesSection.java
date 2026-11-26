import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class FeesSection {
    private Connection connect() {
        String url = "jdbc:mysql://localhost:3306/fees_management";
        String user = "root";
        String password = "";
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

  public void addFees() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter student ID: ");
        int studentId = scanner.nextInt();
        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        String sql = "INSERT INTO fees (student_id, amount, payment_date) VALUES (?, ?, NOW())";
        try (Connection conn = connect(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            pstmt.setDouble(2, amount);
            pstmt.executeUpdate();
            System.out.println("Fees added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
 public void viewFees() {
        String sql = "SELECT * FROM fees";
        try (Connection conn = connect(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + ", Student ID: " + rs.getInt("student_id") + ", Amount: " + rs.getDouble("amount") + ", Payment Date: " + rs.getDate("payment_date"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

