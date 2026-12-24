package fr.eni.avis.bo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Document(collection = "reviews")
public class Avis {
	
	@Id
	private String id;
	
	@Field(name="pedagogical_note")
	private int notePedagogie;
	
	@Field(name="pedagogical_commentary")
	private String commentairePedagogie;
	
	@Field(name="course_note")
	private int noteCours;
	
	@Field(name="course_commentary")
	private String commentaireCours;
	
	@Field("student")
	private Stagiaire stagiaire;
	
	@DocumentReference
	@Field("trainer_id")
	private Formateur formateur;
	
	@DBRef
	@Field("computer_course_id")
	private Cours cours;
}
