package fr.eni.demo.bll;

import java.util.List;

import org.springframework.stereotype.Service;

import fr.eni.demo.bo.Formateur;


public interface FormateurService {


	List<Formateur> getFormateurs();
	Formateur findByEmail(String emailFormateur);
}
