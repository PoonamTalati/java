package fr.eni.tp.filmotheque.dal;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import fr.eni.tp.filmotheque.bo.Film;
import fr.eni.tp.filmotheque.bo.Participant;

@Repository
public class FilmDAOImpl implements FilmDAO {

	public static final String FINDALL = "SELECT id,titre,annee,duree,synopsis,id_realisateur,id_genre FROM FILM";
	public static final String FIND_BY_ID = "SELECT titre FROM FILM WHERE id=:id";
	public static final String FINDALL_BY_ID = "SELECT id,titre,annee,duree,synopsis,id_realisateur,id_genre FROM FILM WHERE id=:id ";
	public static final String INSERT_FILM = "INSERT INTO FILM(titre,annee,duree,synopsis,id_realisateur,id_genre) VALUES (:titre,:annee,:duree,:synposis,:id_realisateur,:id_genre)";

	private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	private final GenreDAO genreDAO;
	private final ParticipantDAO participantDAO;

	public FilmDAOImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate, GenreDAO genreDAO,
			ParticipantDAO participantDAO) {
		this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
		this.genreDAO = genreDAO;
		this.participantDAO = participantDAO;
	}

	@Override
	public Film read(long id) {
		MapSqlParameterSource namedSQLParameter = new MapSqlParameterSource();
		namedSQLParameter.addValue("id", id);
		return namedParameterJdbcTemplate.queryForObject(FINDALL_BY_ID, namedSQLParameter,
				new FilmRowMapper(genreDAO, participantDAO));
	}

	@Override
	public List<Film> findall() {
		return namedParameterJdbcTemplate.query(FINDALL, new FilmRowMapper(genreDAO, participantDAO));
	}

	@Override
	public String findTitre(long idFilm) {
		MapSqlParameterSource namedSQLParameter = new MapSqlParameterSource();
		namedSQLParameter.addValue("id", idFilm);

		return namedParameterJdbcTemplate.queryForObject(FIND_BY_ID, namedSQLParameter, String.class);
	}

	@Override
	public void create(Film f) {
		KeyHolder keyholder = new GeneratedKeyHolder();

		MapSqlParameterSource namedSQLParameter = new MapSqlParameterSource();
		namedSQLParameter.addValue("titre", f.getTitre());
		namedSQLParameter.addValue("duree", f.getDuree());
		namedSQLParameter.addValue("annee", f.getAnnee());
		namedSQLParameter.addValue("synposis", f.getSynopsis());
		namedSQLParameter.addValue("id_genre", f.getGenre() != null ? f.getGenre().getId() : null);
		namedSQLParameter.addValue("id_realisateur", f.getRealisateur() != null ? f.getRealisateur().getId() : null);

		namedParameterJdbcTemplate.update(INSERT_FILM, namedSQLParameter, keyholder, new String[] { "id" });
		if (keyholder.getKey() != null) {
			f.setId(keyholder.getKey().longValue());
		}
		if (f.getActeurs() != null && f.getId() > 0) {
			Set<Long> seenActorIds = new HashSet<>();
			for (Participant acteur : f.getActeurs()) {
				if (acteur != null && acteur.getId() > 0 && seenActorIds.add(acteur.getId())) {
					participantDAO.createActeur(acteur.getId(), f.getId());
				}
			}
		}
	}
}

class FilmRowMapper implements RowMapper<Film> {

	private final GenreDAO genreDAO;
	private final ParticipantDAO participantDAO;

	public FilmRowMapper(GenreDAO genreDAO, ParticipantDAO participantDAO) {
		this.genreDAO = genreDAO;
		this.participantDAO = participantDAO;
	}

	@Override
	public Film mapRow(ResultSet rs, int rowNum) throws SQLException {
		Film film = new Film();
		long idFilm = rs.getLong("id");
		film.setId(idFilm);
		film.setTitre(rs.getString("titre"));
		film.setAnnee(rs.getInt("annee"));
		film.setDuree(rs.getInt("duree"));
		film.setSynopsis(rs.getString("synopsis"));

		long idgen = rs.getLong("id_genre");
		if (!rs.wasNull()) {
			film.setGenre(genreDAO.read(idgen));
		}

		long idRealisateur = rs.getLong("id_realisateur");
		if (!rs.wasNull()) {
			film.setRealisateur(participantDAO.read(idRealisateur));
		}

		film.setActeurs(participantDAO.findActeurs(idFilm));
		return film;
	}
}