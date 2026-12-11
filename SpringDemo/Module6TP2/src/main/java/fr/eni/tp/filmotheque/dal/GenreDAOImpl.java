package fr.eni.tp.filmotheque.dal;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import fr.eni.tp.filmotheque.bo.Genre;

@Repository
public class GenreDAOImpl implements GenreDAO {
	public static String FINDALL = "SELECT id,titre FROM Genre";
	public static String FIND_BY_ID = "SELECT id,titre FROM Genre WHERE id=:id";

	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	public GenreDAOImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
		this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
	}
	@Override
	public Genre read(long id) {

		MapSqlParameterSource namedSQLParameter = new MapSqlParameterSource();
		namedSQLParameter.addValue("id", id);
		return namedParameterJdbcTemplate.queryForObject(FIND_BY_ID, namedSQLParameter,
				new BeanPropertyRowMapper<>(Genre.class));
	}

	@Override
	public List<Genre> findall() {
		return namedParameterJdbcTemplate.query(FINDALL, new BeanPropertyRowMapper<>(Genre.class));
	}

}
