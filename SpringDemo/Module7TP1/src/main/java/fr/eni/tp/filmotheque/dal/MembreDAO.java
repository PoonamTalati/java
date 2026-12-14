package fr.eni.tp.filmotheque.dal;

import java.util.List;

import fr.eni.tp.filmotheque.bo.Membre;

public interface MembreDAO {
	public Membre read(long id);

	public Membre read(String email);
	public List<Membre> findall();
}
