package fr.eni.tp.filmotheque.dal;

import java.util.List;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Repository;

import fr.eni.tp.filmotheque.bo.Participant;

@Repository
public class ParticipantDAOImpl implements ParticipantDAO {
	public static final String FINDALL = "SELECT id,nom,prenom FROM Participant";
	public static final String FIND_BY_ID = "SELECT id,nom,prenom FROM Participant WHERE id=:id";
	public static final String FIND_BY_FILMID = "SELECT p.id,p.nom,p.prenom FROM Participant p INNER JOIN  Acteurs a ON p.id=a.id_participant WHERE a.id_film=:idFilm";
	public static final String INSERT = "INSERT INTO ACTEURS(id_film,id_participant) VALUES(:idFilm,:idParticipant)";

	private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	public ParticipantDAOImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
		this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
	}
	@Override
	public Participant read(long id) {
		MapSqlParameterSource namedSQLParameter = new MapSqlParameterSource();
		namedSQLParameter.addValue("id", id);
		return namedParameterJdbcTemplate.queryForObject(FIND_BY_ID, namedSQLParameter,
				new BeanPropertyRowMapper<>(Participant.class));
	}

	@Override
	public List<Participant> findall() {
		return namedParameterJdbcTemplate.query(FINDALL, new BeanPropertyRowMapper<>(Participant.class));
	}

	@Override
	public List<Participant> findActeurs(long idFilm) {

		SimpleJdbcCall simpleJdbcCall = new SimpleJdbcCall(namedParameterJdbcTemplate.getJdbcTemplate())
				.withProcedureName("FindActeurs")
				.returningResultSet("acteurs", new BeanPropertyRowMapper<>(Participant.class));

		MapSqlParameterSource in = new MapSqlParameterSource();
		in.addValue("idFilm", idFilm);

		Map<String, @Nullable Object> out = simpleJdbcCall.execute(in);

		if (out.get("acteurs") != null) {
			List<Participant> listofActeurs = (List<Participant>) out.get("acteurs");
			return listofActeurs;
		}

		return null;
	}

	@Override
	public void createActeur(long idParticipant, long idFilm) {
		MapSqlParameterSource namedSQLParameter = new MapSqlParameterSource();
		namedSQLParameter.addValue("idFilm", idFilm);
		namedSQLParameter.addValue("idParticipant", idParticipant);
		namedParameterJdbcTemplate.update(INSERT, namedSQLParameter);
	}

}

