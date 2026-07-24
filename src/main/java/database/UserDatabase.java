package database;

import Entity.Credentials;
import Entity.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDatabase {

    public List<User> getAllUsers() {

        List<User> usersList = new ArrayList<>();

        String sql = "SELECT u.user_id, u.first_name, u.last_name, c.username, c.login_password " +
                "FROM users u INNER JOIN credentials c " +
                "ON u.credentials_id = c.credentials_id";

        try (Connection con = DatabaseUtility.getDatabaseConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setFirstName(rs.getString("first_name"));
                user.setLastName(rs.getString("last_name"));

                Credentials credentials = new Credentials();
                credentials.setUsername(rs.getString("username"));
                credentials.setLoginPassword(rs.getString("login_password"));

                user.setCredentials(credentials);

                usersList.add(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usersList;
    }

    public boolean save(User user) {

        boolean isUserSaved = false;

        String sql1 = "INSERT INTO credentials(username,login_password) VALUES(?,?)";
        String sql2 = "INSERT INTO users(first_name,last_name,credentials_id) VALUES(?,?,?)";

        try (Connection con = DatabaseUtility.getDatabaseConnection()) {

            con.setAutoCommit(false);

            PreparedStatement ps1 =
                    con.prepareStatement(sql1, Statement.RETURN_GENERATED_KEYS);

            ps1.setString(1, user.getCredentials().getUsername());
            ps1.setString(2, user.getCredentials().getLoginPassword());

            int rows = ps1.executeUpdate();

            if (rows > 0) {

                ResultSet rs = ps1.getGeneratedKeys();

                if (rs.next()) {

                    int credentialsId = rs.getInt(1);

                    PreparedStatement ps2 = con.prepareStatement(sql2);

                    ps2.setString(1, user.getFirstName());
                    ps2.setString(2, user.getLastName());
                    ps2.setInt(3, credentialsId);

                    rows = ps2.executeUpdate();

                    if (rows > 0) {

                        con.commit();
                        isUserSaved = true;

                    } else {

                        con.rollback();

                    }

                }

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return isUserSaved;
    }

    public User findByUsernameAndLoginPassword(String username, String loginPassword) {

        User user = null;

        String sql = "SELECT u.first_name,u.last_name FROM users u " +
                "INNER JOIN credentials c ON u.credentials_id=c.credentials_id " +
                "WHERE c.username=? AND c.login_password=?";

        try (Connection con = DatabaseUtility.getDatabaseConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, loginPassword);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setFirstName(rs.getString("first_name"));
                user.setLastName(rs.getString("last_name"));

                Credentials credentials = new Credentials();
                credentials.setUsername(username);
                credentials.setLoginPassword(loginPassword);

                user.setCredentials(credentials);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return user;
    }

    public boolean updateLoginPasswordByUsername(String username, String newPassword) {

        boolean updated = false;

        String sql = "UPDATE credentials SET login_password=? WHERE username=?";

        try (Connection con = DatabaseUtility.getDatabaseConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newPassword);
            ps.setString(2, username);

            updated = ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return updated;
    }

    public boolean deleteByUserId(int userId) {

        boolean deleted = false;

        String sql = "DELETE FROM users WHERE user_id=?";

        try (Connection con = DatabaseUtility.getDatabaseConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            deleted = ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return deleted;
    }
}