package service;

import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class SettlementService {

    public void showBalances() {
        String sql = "SELECT u1.name AS from_user, u2.name AS to_user, SUM(t.amount) AS amount " +
                     "FROM transactions t " +
                     "JOIN users u1 ON t.from_user = u1.user_id " +
                     "JOIN users u2 ON t.to_user = u2.user_id " +
                     "GROUP BY t.from_user, t.to_user";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== Current Balances =====");
            boolean hasData = false;

            while(rs.next()) {
                System.out.println(rs.getString("from_user") + " owes " +
                                   rs.getString("to_user") + " ₹" +
                                   rs.getDouble("amount"));
                hasData = true;
            }

            if(!hasData) System.out.println("No pending balances found.");

        } catch(Exception e) { e.printStackTrace(); }
    }
}
