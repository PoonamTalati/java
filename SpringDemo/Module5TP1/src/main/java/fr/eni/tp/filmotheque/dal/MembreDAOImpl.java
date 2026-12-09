package fr.eni.tp.filmotheque.dal;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import fr.eni.tp.filmotheque.bo.Membre;

@Repository
public class MembreDAOImpl implements MembreDAO {
	public static final String FINDALL = "SELECT id,nom,prenom,password,email,admin FROM MEMBRE";
	public static final String FIND_BY_ID = "SELECT id,nom,prenom,email,password,admin FROM MEMBRE WHERE id=:id";
	public static final String FIND_BY_EMAIL = "SELECT id,nom,prenom,email,password,admin FROM MEMBRE WHERE email=:email";


	private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	public MembreDAOImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
		this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
	}
	@Override
	public Membre read(long id) {

		MapSqlParameterSource namedSQLParameter = new MapSqlParameterSource();
		namedSQLParameter.addValue("id", id);
		return namedParameterJdbcTemplate.queryForObject(FIND_BY_ID, namedSQLParameter,
				new MemberRowMapper());
	}

	@Override
	public List<Membre> findall() {
		return namedParameterJdbcTemplate.query(FINDALL, new MemberRowMapper());
	}

	@Override
	public Membre read(String email) {
		MapSqlParameterSource namedSQLParameter = new MapSqlParameterSource();
		namedSQLParameter.addValue("email", email);
		return namedParameterJdbcTemplate.queryForObject(FIND_BY_EMAIL, namedSQLParameter,
				new MemberRowMapper());
	}

}

class MemberRowMapper implements RowMapper<Membre> {
	@Override
	public Membre mapRow(ResultSet rs, int rowNum) throws SQLException {
		Membre membre = new Membre();
		membre.setId(rs.getLong("id"));
		membre.setAdmin(rs.getBoolean("admin"));
		membre.setNom(rs.getString("nom"));
		membre.setPrenom(rs.getString("prenom"));
		membre.setPseudo(rs.getString("email"));
		membre.setMotDePasse(rs.getString("password"));
		return membre;

	}
}
