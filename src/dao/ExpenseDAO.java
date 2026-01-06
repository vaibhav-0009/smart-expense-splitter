package dao;

import model.Expense;
import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ExpenseDAO {

    public int addExpense(Expense expense) {
        String sql = "INSERT INTO expenses(group_id,paid_by,amount,description) VALUES(?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, expense.getGroupId());
            ps.setInt(2, expense.getPaidBy());
            ps.setDouble(3, expense.getAmount());
            ps.setString(4, expense.getDescription());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()) {
                int id = rs.getInt(1);
                expense.setExpenseId(id);
                return id;
            }
        } catch(Exception e) { e.printStackTrace(); }
        return 0;
    }
}
