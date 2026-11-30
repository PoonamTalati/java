package fr.eni.demo.dal.mock;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import fr.eni.demo.bo.Formateur;
import fr.eni.demo.dal.FormateurDAO;

@Repository
public class FormateurDAOBouchon implements FormateurDAO {

	private static final List<Formateur> lstFormateurs = new ArrayList<>();

	static {
		lstFormateurs.add(new Formateur("Baille", "Anne-Lise", "abaille@campus-eni.fr"));
		lstFormateurs.add(new Formateur("Gobin", "Stéphane", "sgobin@campus-eni.fr"));
		lstFormateurs.add(new Formateur("Trillard", "Julien", "jtrillard@campus-eni.fr"));
		lstFormateurs.add(new Formateur("Coach", "Coach", "coach@campus-eni.fr"));
	}

	@Override
	public void create(Formateur formateur) {
		lstFormateurs.add(formateur);
	}

	@Override
	public List<Formateur> findAll() {
		return lstFormateurs;
	}

	@Override
	public Formateur read(String emailFormateur) {
		return lstFormateurs.stream()
				.filter(item -> item.getEmail().equals(emailFormateur))
				.findAny()
				.orElse(null);
	}
}