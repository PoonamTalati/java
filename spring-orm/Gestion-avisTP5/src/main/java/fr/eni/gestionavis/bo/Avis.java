package fr.eni.gestionavis.bo;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DocumentReference;
import org.springframework.data.mongodb.core.mapping.Field;

import fr.eni.gestionavis.bo.vin.Bouteille;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Document(collection = "reviews")
public class Avis {
	@Id
	private String id;
	
	@Field(name = "note")
	private int note;
	
	@Field(name = "commentary")
	private String commentaire;
	
	@Field(name = "date")
	private LocalDateTime date;
	
	@Field("client")
	private Client client;
	
	@DBRef
	@Field("bottle_id")
	private Bouteille bouteille;
	
	 
}
