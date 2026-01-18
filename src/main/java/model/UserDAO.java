package model;

import utils.DbUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {
    String sql = "SELECT * FROM tblUsers "
            + " WHERE userID=?";

    public User getUserByID(String userID) {
        String sql = "SELECT * FROM tblUsers WHERE userID=?";
        User user = null;
        try (Connection connection = DbUtils.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);) {
            ps.setString(1, userID);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                user = new User(
                        rs.getString("userID"),
                        rs.getString("fullName"),
                        rs.getString("password"),
                        rs.getString("roleID"),
                        rs.getBoolean("status")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();

        }
        return user;
    }

    public User login(String username, String password) {
        User u = getUserByID(username);
        if (u != null) {
            return u.getPassword().equals(password) ? u : null;
        } else {
            return null;
        }
    }

    public boolean isUserExist(User u) {
        return getUserByID(u.getUserID()) != null;
    }


    public boolean addUser(User user) {
        if (!isUserExist(user)) {
            String sql = "INSERT INTO tblUsers(userID, fullName, password, roleID, status) "
                    + " VALUES(?,?,?,?,?)";
            try (Connection connection = DbUtils.getConnection();
                 PreparedStatement ps = connection.prepareStatement(sql);) {
                ps.setString(1, user.getUserID());
                ps.setString(2, user.getFullName());
                ps.setString(3, user.getPassword());
                ps.setString(4, user.getRoleID());
                ps.setBoolean(5, user.isStatus());
                int rowsAffected = ps.executeUpdate();
                return rowsAffected > 0;
            } catch (Exception e) {
                System.out.println("Error adding user: " + e.getMessage());
                return false;
            }
        }
        return false;
    }

}
