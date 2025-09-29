package glop.back.ciblOrgaSport.testBD;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class TotoService {

    private final JdbcTemplate jdbcTemplate;

    public TotoService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // Méthode pour ajouter un nom dans la table toto
    public void addNom(String nom) {
        String sql = "INSERT INTO toto (nom) VALUES (?)";
        jdbcTemplate.update(sql, nom);
    }
}
