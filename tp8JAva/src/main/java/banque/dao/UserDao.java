package banque.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import banque.config.ConnexionBD;
import banque.entities.Role;
import banque.entities.User;
import banque.repository.UserRepository;

public class UserDao implements UserRepository{
    @Override
    public User save(User u) {
       
        
        String sql = "INSERT INTO USERS VALUES(?, ?, ?)";
        
        try {
            Connection cn = ConnexionBD.getConnexion();
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, u.getEmail());
            ps.setString(2, u.getPassword());
            ps.setObject(3, u.getRole().name());
            ps.executeUpdate();
        } catch (SQLException e) {
            
            e.printStackTrace();
        }
        return u;
    }
    
    @Override

    public User findByEmail(String email) {
        String sql = "SELECT * FROM USERS WHERE email = ?"; 

        try (Connection cn = ConnexionBD.getConnexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setEmail(rs.getString("email"));
                    u.setPassword(rs.getString("password"));
                    u.setRole(Role.valueOf(rs.getString("role")));
                    return u;
                }
            }
            return null; 

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par email", e);
        }
    }
}


