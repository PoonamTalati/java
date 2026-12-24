package fr.eni.avis.bo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@EqualsAndHashCode(of = { "reference", "filiere" })
@Document(collection = "computer_science")
public class Cours {

	@Id 
	private String reference;
	
	@Field(name = "computer_science_course") 
	private String filiere;
	
	@Field(name = "Title")
	private String titre;
	
	@Field(name = "Duration")
	private int duree;
}
