package fr.eni.demo.dal;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import fr.eni.demo.bo.Formateur;

@Repository
public class FormateurDAOImpl implements FormateurDAO {

	private final String INSERT_FORMATEURS = "INSERT INTO FORMATEURS(email, nom, prenom) VALUES (:email, :nom, :prenom)";
	private static String FIND_BY_ID = "SELECT id,titre,duree FROM COURS_ENI WHERE id=:id";
	private final String FIND_BY_EMAIL = "SELECT email, nom, prenom FROM FORMATEURS WHERE EMAIL = :email";
	private final String FIND_ALL = "SELECT email, nom, prenom FROM FORMATEURS";
	private final String UPDATE = "UPDATE FORMATEURS SET nom = :nom, prenom = :prenom WHERE email = :email";
	private final String COUNT_EMAIL = "SELECT count(email) FROM FORMATEURS WHERE email = :email";
	@Autowired
	private NamedParameterJdbcTemplate namedJdbcParameterTemplate;
	@Override
	public void create(Formateur formateur) {

		MapSqlParameterSource namedSQLParameter=new MapSqlParameterSource();
		namedSQLParameter.addValue("email", formateur.getEmail());
		namedSQLParameter.addValue("nom", formateur.getNom());
		namedSQLParameter.addValue("prenom", formateur.getPrenom());
		namedJdbcParameterTemplate.update(INSERT_FORMATEURS, namedSQLParameter);
	}

	@Override
	public Formateur read(String emailFormateur) {

		MapSqlParameterSource namedSQLParameter = new MapSqlParameterSource();
		namedSQLParameter.addValue("email", emailFormateur);

		return namedJdbcParameterTemplate.queryForObject(FIND_BY_EMAIL, namedSQLParameter,
				new BeanPropertyRowMapper<>(Formateur.class));

	}

	@Override
	public void update(Formateur formateur) {

		MapSqlParameterSource namedSQLParameter = new MapSqlParameterSource();
		namedSQLParameter.addValue("email", formateur.getEmail());
		namedSQLParameter.addValue("nom", formateur.getNom());
		namedSQLParameter.addValue("prenom", formateur.getPrenom());
		namedJdbcParameterTemplate.update(UPDATE, namedSQLParameter);
	}

	@Override
	public List<Formateur> findAll() {

		return namedJdbcParameterTemplate.query(FIND_ALL, new BeanPropertyRowMapper<>(Formateur.class));

	}

	@Override
	public int uniqueEmail(String email) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("email", email);
		return namedJdbcParameterTemplate.queryForObject(COUNT_EMAIL, namedParameters, Integer.class);
	}

}
