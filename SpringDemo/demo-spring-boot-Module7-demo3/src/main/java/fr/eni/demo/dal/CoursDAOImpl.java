package fr.eni.demo.dal;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import fr.eni.demo.bo.Cours;

@Repository
public class CoursDAOImpl implements CoursDAO {

	private static String FIND_BY_ID = "SELECT id,titre,duree FROM COURS_ENI WHERE id=:id";
	private static String FINDALL = "SELECT id,titre,duree FROM COURS_ENI";
	private static String FIND_BY_EMAIL = "SELECT id,titre,duree FROM COURS_ENI c "
			+ " INNER JOIN COURS_FORMATEUR cf ON c.id=cf.id_cours" + " WHERE cf.email_formateur=:email";
	private static String INSERT_COURS = "INSERT INTO COURS_FORMATEUR(email_formateur,id_cours) VALUES(:email,:id)";
	private final String COUNT_ID_IN_LIST = "select count(id) from COURS_ENI where id in (:lst_id_cours)";

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	@Override
	public Cours read(long id) {
		MapSqlParameterSource namedSqlParametre = new MapSqlParameterSource();
		namedSqlParametre.addValue("id", id);
		return namedParameterJdbcTemplate.queryForObject(FIND_BY_ID, namedSqlParametre,
				new BeanPropertyRowMapper<>(Cours.class));

	}

	@Override
	public List<Cours> findAll() {
		return namedParameterJdbcTemplate.query(FINDALL, new BeanPropertyRowMapper<>(Cours.class));
	}

	@Override
	public List<Cours> findByFormateur(String emailFormateur) {
		MapSqlParameterSource namedSqlParametre = new MapSqlParameterSource();
		namedSqlParametre.addValue("email", emailFormateur);
		return namedParameterJdbcTemplate.query(FIND_BY_EMAIL, namedSqlParametre,
				new BeanPropertyRowMapper<>(Cours.class));

	}

	@Override
	public void insertCoursFormateur(long idCours, String emailFormateur) {
		MapSqlParameterSource namedSqlParametre = new MapSqlParameterSource();
		namedSqlParametre.addValue("email", emailFormateur);
		namedSqlParametre.addValue("id", idCours);
		namedParameterJdbcTemplate.update(INSERT_COURS, namedSqlParametre);

	}
	
	@Override
	public boolean validateListOfCourseIds(List<Cours> lstCours) {
		// Liste des identifiants des cours
		List<Long> lstId = lstCours.stream().map(Cours::getId).collect(Collectors.toList());
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("lst_id_cours", lstId);
		int nbIds = namedParameterJdbcTemplate.queryForObject(COUNT_ID_IN_LIST, namedParameters, Integer.class);
		return lstId.size() == nbIds;
	}

}
