package glop.back.ciblOrgaSport.testBD;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class TotoRepository {

    private final JdbcTemplate jdbcTemplate;

    public TotoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(String nom) {
        jdbcTemplate.update("INSERT INTO toto (nom) VALUES (?)", nom);
    }

    public List<String> findAllNoms() {
        return jdbcTemplate.query(
            "SELECT nom FROM toto",
            (rs, rowNum) -> rs.getString("nom")
        );
    }
}
