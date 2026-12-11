package fr.eni.tp.filmotheque.dal;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import fr.eni.tp.filmotheque.bo.Avis;
import fr.eni.tp.filmotheque.bo.Membre;

@Repository
public class AvisDAOImpl implements AvisDAO {

	private static final String INSERT = "INSERT INTO AVIS (note, commentaire, id_membre, id_film) VALUES (:note, :commentaire, :idMembre, :idFilm)";

	private static final String FIND_BY_FILM = "SELECT id, note, commentaire, id_membre, id_film FROM AVIS WHERE id_film = :idFilm ";

	private final String COUNT_AVIS_BY_Particular = "SELECT count(id) FROM Avis WHERE id_membre = :id_membre and id_film=:id_film";

	private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	private final MembreDAO membreDAO;

	public AvisDAOImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate, MembreDAO memberDAO) {
		this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
		this.membreDAO = memberDAO;

	}
	@Override
	public void create(Avis avis, long idFilm) {

		KeyHolder keyHolder = new GeneratedKeyHolder();
		MapSqlParameterSource namedSQLParameter = new MapSqlParameterSource();
		namedSQLParameter.addValue("note", avis.getNote());
		namedSQLParameter.addValue("commentaire", avis.getCommentaire());
		namedSQLParameter.addValue("idMembre", avis.getMembre() != null ? avis.getMembre().getId() : null);
		namedSQLParameter.addValue("idFilm", idFilm);

		namedParameterJdbcTemplate.update(INSERT, namedSQLParameter, keyHolder, new String[] { "id" });
		if (keyHolder.getKey() != null) {
			avis.setId(keyHolder.getKey().longValue());
		}

	}

	@Override
	public List<Avis> findByFilm(long idFilm) {
		MapSqlParameterSource namedSQLParameter = new MapSqlParameterSource();
		namedSQLParameter.addValue("idFilm", idFilm);
		return namedParameterJdbcTemplate.query(FIND_BY_FILM, namedSQLParameter, new AvisRowMapper(membreDAO));
	}

	@Override
	public int uniqueAvis(long id_membre, long id_film) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("id_membre", id_membre);
		namedParameters.addValue("id_film", id_film);
		return namedParameterJdbcTemplate.queryForObject(COUNT_AVIS_BY_Particular, namedParameters, Integer.class);
	}
}

class AvisRowMapper implements RowMapper<Avis> {
	private final MembreDAO membreDAO;

	public AvisRowMapper(MembreDAO membreDAO) {
		this.membreDAO = membreDAO;
	}
	@Override
	public Avis mapRow(ResultSet rs, int rowNum) throws SQLException {
		Membre membre = new Membre();
		membre.setId(rs.getLong("id_membre"));

		Avis avis = new Avis();
		avis.setCommentaire(rs.getString("commentaire"));
		avis.setNote(rs.getInt("note"));
		avis.setId(rs.getLong("id"));
		long idMembre = rs.getLong("id_membre");
		if (!rs.wasNull()) {
			avis.setMembre(membreDAO.read(idMembre));
		}
		return avis;

	}

}

