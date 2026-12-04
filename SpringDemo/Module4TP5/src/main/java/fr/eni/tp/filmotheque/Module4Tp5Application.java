package fr.eni.tp.filmotheque;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import fr.eni.tp.filmotheque.controller.FilmController;

@SpringBootApplication
public class Module4Tp5Application {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Module4Tp5Application.class, args);

        FilmController controller = context.getBean(FilmController.class);
        System.out.println("\nLe film d'identiant 1 est : ");
		//controller.afficherUnFilm(1);
		
		
		// Affichage de la liste des films
		System.out.println("\n");
		//controller.afficherFilms();

    }
}