package dao;

import model.Group;
import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class GroupDAO {

    public int createGroup(Group group) {
        String sql = "INSERT INTO groups_(group_name) VALUES(?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, group.getGroupName());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()) {
                int id = rs.getInt(1);
                group.setGroupId(id);
                System.out.println("✅ Group created with ID: " + id);
                return id;
            }
        } catch(Exception e) { e.printStackTrace(); }
        return 0;
    }

    public void addMember(int groupId, int userId) {
        String sql = "INSERT INTO group_members(group_id,user_id) VALUES(?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, groupId);
            ps.setInt(2, userId);
            ps.executeUpdate();
            System.out.println("✅ Member added to group: userId=" + userId);
        } catch(Exception e) { e.printStackTrace(); }
    }
}
