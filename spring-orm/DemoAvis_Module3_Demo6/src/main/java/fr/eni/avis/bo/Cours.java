package fr.eni.avis.bo;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "computer_science")
public class Cours {

	@Id
	private CoursId id;
	
	@Field(name = "Title")
	private String titre;
	
	@Field(name = "Duration")
	private int duree;
}
