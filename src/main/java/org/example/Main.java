import org.example.Account;
import org.example.Bank;
import org.example.DBConnection;
import java.sql.Connection;
import java.sql.*;
import java.util.List;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        Connection conn = DBConnection.getConnection();
        Statement stmt = conn.createStatement();
/*
        String sql = "INSERT INTO customers VALUES (?, ?, ?)";
        PreparedStatement ps1 = conn.prepareStatement(sql);
        ps1.setInt(1, 101);
        ps1.setString(2, "Uali Kylyshbek");
        ps1.setString(3, "Astana");
        ps1.executeUpdate();

        String sql1 = "UPDATE customers SET address=? WHERE id=?";
        PreparedStatement ps2 = conn.prepareStatement(sql1);
        ps2.setString(1, "Almaty");
        ps2.setInt(2, 1);
        ps2.executeUpdate();

        String sql2 = "DELETE FROM customers WHERE id=?";
        PreparedStatement ps3 = conn.prepareStatement(sql2);
        ps3.setInt(1, 1);
        ps3.executeUpdate();

        String sql = """
                ALTER TABLE customers
                ADD COLUMN age INT
                """;
        stmt.executeUpdate(sql);
*/
        String sql3 = "SELECT * FROM customers";
        ResultSet rs = stmt.executeQuery(sql3);
        while (rs.next()) {
            System.out.println(rs.getInt("id")+":"+rs.getString("name")+'-'+ rs.getInt("age"));
        }
    }
}

