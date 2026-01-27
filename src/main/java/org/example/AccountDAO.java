package org.example;

import org.example.DBConnection;
import org.example.Account;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDAO {

    public void save(Account account) {
        String sql = """
            INSERT INTO accounts (account_number, balance, customer_id, account_type)
            VALUES (?, ?, ?, ?)
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, account.getAccountNumber());
            ps.setDouble(2, account.getBalance());
            ps.setInt(3, account.getOwner().getId());
            ps.setString(4, "Savings");

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateBalance(String number, double balance) {
        String sql = "UPDATE accounts SET balance=? WHERE account_number=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, balance);
            ps.setString(2, number);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
