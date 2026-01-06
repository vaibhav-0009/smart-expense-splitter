package dao;

import model.Transaction;
import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransactionDAO {

    public void addTransaction(Transaction t) {
        String sql = "INSERT INTO transactions(from_user,to_user,amount,expense_id) VALUES(?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, t.getFromUser());
            ps.setInt(2, t.getToUser());
            ps.setDouble(3, t.getAmount());
            ps.setInt(4, t.getExpenseId());
            ps.executeUpdate();
            System.out.println("✅ Transaction added: from=" + t.getFromUser() + " to=" + t.getToUser());
        } catch(Exception e) { e.printStackTrace(); }
    }
}
