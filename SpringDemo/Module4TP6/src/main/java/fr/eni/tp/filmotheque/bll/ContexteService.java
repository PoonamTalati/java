package fr.eni.tp.filmotheque.bll;

import java.util.List;

import fr.eni.tp.filmotheque.bo.Membre;

public interface ContexteService {
	public Membre charger(String email);

	public List<Membre> getAllMembre();
}
