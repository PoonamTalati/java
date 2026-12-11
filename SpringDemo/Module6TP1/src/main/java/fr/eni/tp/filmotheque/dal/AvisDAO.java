package fr.eni.tp.filmotheque.dal;

import java.util.List;

import fr.eni.tp.filmotheque.bo.Avis;

public interface AvisDAO {

	public void create(Avis avis, long idFilm);

	public List<Avis> findByFilm(long idFilm);

	int uniqueAvis(long id_membre, long id_film);

}
