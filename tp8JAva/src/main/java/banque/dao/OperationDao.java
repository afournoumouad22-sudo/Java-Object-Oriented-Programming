package banque.dao;

import banque.config.ConnexionBD;
import banque.entities.Operation;
import banque.entities.TypeOperation;
import banque.exceptions.BDException;
import banque.repository.OperationRepository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class OperationDao implements OperationRepository {

    @Override
    public void save(Operation o) {
        ConnexionBD.commit(() -> {
            String sql = "INSERT INTO operation (compte_id, type, montant, date_operation) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = ConnexionBD.getConnexion().prepareStatement(sql)) {
                ps.setInt(1, o.getCompteId());
                ps.setString(2, o.getType().name());
                ps.setDouble(3, o.getMontant());
                ps.setTimestamp(4, Timestamp.valueOf(o.getDate()));
                ps.executeUpdate();
            }
        });
    }

    @Override
    public List<Operation> findByCompte(int compteId) {
        List<Operation> liste = new ArrayList<>();
        String sql = "SELECT id, compte_id, type, montant, date_operation "
                + "FROM operation WHERE compte_id = ? ORDER BY id";
        try (PreparedStatement ps = ConnexionBD.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, compteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(new Operation(
                            rs.getInt("id"),
                            rs.getInt("compte_id"),
                            TypeOperation.valueOf(rs.getString("type")),
                            rs.getDouble("montant"),
                            rs.getTimestamp("date_operation").toLocalDateTime()));
                }
            }
        } catch (SQLException e) {
            throw new BDException("Erreur findByCompte", e);
        }
        return liste;
    }
}
