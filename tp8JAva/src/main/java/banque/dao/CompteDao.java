package banque.dao;

import banque.config.ConnexionBD;
import banque.entities.CompteBancaire;
import banque.exceptions.BDException;
import banque.repository.CompteRepository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CompteDao implements CompteRepository {

    @Override
    public void save(CompteBancaire c) {
        if (c.getId() == null) insert(c);
        else update(c);
    }

    private void insert(CompteBancaire c) {
        ConnexionBD.commit(() -> {
            String sql = "INSERT INTO compte (titulaire, solde) VALUES (?, ?)";
            try (PreparedStatement ps = ConnexionBD.getConnexion()
                    .prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, c.getTitulaire());
                ps.setDouble(2, c.getSolde());
                ps.executeUpdate();
                try (ResultSet cles = ps.getGeneratedKeys()) {
                    if (cles.next()) c.setId(cles.getInt(1));
                }
            }
        });
    }

    private void update(CompteBancaire c) {
        ConnexionBD.commit(() -> {
            String sql = "UPDATE compte SET titulaire = ?, solde = ? WHERE id = ?";
            try (PreparedStatement ps = ConnexionBD.getConnexion().prepareStatement(sql)) {
                ps.setString(1, c.getTitulaire());
                ps.setDouble(2, c.getSolde());
                ps.setInt(3, c.getId());
                ps.executeUpdate();
            }
        });
    }

    @Override
    public Optional<CompteBancaire> findById(int id) {
        String sql = "SELECT id, titulaire, solde FROM compte WHERE id = ?";
        try (PreparedStatement ps = ConnexionBD.getConnexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new BDException("Erreur findById", e);
        }
    }

    @Override
    public List<CompteBancaire> findAll() {
        List<CompteBancaire> liste = new ArrayList<>();
        String sql = "SELECT id, titulaire, solde FROM compte ORDER BY id";
        try (PreparedStatement ps = ConnexionBD.getConnexion().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) liste.add(map(rs));
        } catch (SQLException e) {
            throw new BDException("Erreur findAll", e);
        }
        return liste;
    }

    private CompteBancaire map(ResultSet rs) throws SQLException {
        return new CompteBancaire(rs.getInt("id"), rs.getString("titulaire"), rs.getDouble("solde"));
    }
}
