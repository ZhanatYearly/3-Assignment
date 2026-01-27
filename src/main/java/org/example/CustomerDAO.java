package org.example;

import org.example.Customer;
import org.example.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

import java.sql.ResultSet;
public class CustomerDAO {

    public void save(Customer customer) {
        String sql = "INSERT INTO customers (id, name, address) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customer.getId());
            ps.setString(2, customer.getName());
            ps.setString(3, customer.getAddress());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateAddress(int id, String newAddress) {
        String sql = "UPDATE customers SET address=? WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, newAddress);
            ps.setInt(2, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
