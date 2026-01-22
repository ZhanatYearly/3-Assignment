import org.example.Account;
import org.example.Bank;
import org.example.Customer;

import java.sql.*;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        Class.forName("org.postgresql.Driver");

        Connection conn = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/BankingSystem",
                "postgres",
                "123456"
        );

        String id1 = "100";
        String name1 = "oLEG";
        String id2 = "99";
        String id3 = "101";
        String name3 = "sULTIK";


        Statement stmt = conn.createStatement();

        String q1 = "UPDATE person SET name = '"+name1+"' WHERE id = '"+id1+"' ";
        int x1 = stmt.executeUpdate(q1);

        String q2 = "DELETE FROM person WHERE id = '" +id2+"' ";
        int x2 = stmt.executeUpdate(q2);

        String q3 = "INSERT INTO person VALUES('"+id3+"', '" +name3+"' ";
        int x3 = stmt.executeUpdate(q3);

        ResultSet rs = stmt.executeQuery("SELECT * FROM person");
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            System.out.println(id + ": " + name);
        }
        rs.close();
        conn.close();

    }
}

