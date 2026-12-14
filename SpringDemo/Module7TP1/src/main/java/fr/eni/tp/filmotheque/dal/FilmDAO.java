package fr.eni.tp.filmotheque.dal;

import java.util.List;

import fr.eni.tp.filmotheque.bo.Film;

public interface FilmDAO {
	public Film read(long id);

	public List<Film> findall();

	public String findTitre(long idFilm);

	public void create(Film f);
}
