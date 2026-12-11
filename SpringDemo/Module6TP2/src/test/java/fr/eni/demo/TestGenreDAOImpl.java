package fr.eni.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.dao.EmptyResultDataAccessException;

import fr.eni.tp.filmotheque.Module6Tp1Application;
import fr.eni.tp.filmotheque.bo.Genre;
import fr.eni.tp.filmotheque.dal.GenreDAO;


@SpringBootTest(classes = Module6Tp1Application.class)
@TestMethodOrder(MethodOrderer.MethodName.class)
public class TestGenreDAOImpl {
	protected final Log logger = LogFactory.getLog(getClass());

	@Autowired
	private GenreDAO genreDAO;

	@Test
	void test01_findall() {
		List<Genre> genres = genreDAO.findall();

		assertNotNull(genres);
		assertFalse(genres.isEmpty());
		logger.info("Genres trouvés : " + genres.size());
	}

	@Test
	void test02_read_existingId() {
		long existingId = 1L;
		Genre genre = genreDAO.read(existingId);

		assertNotNull(genre);
		assertEquals(existingId, genre.getId());
		assertNotNull(genre.getTitre());
		logger.info("Genre lu : " + genre);
	}

	@Test
	void test03_read_unknownId() {
		assertThrows(EmptyResultDataAccessException.class, () -> genreDAO.read(-1L));
	}
}