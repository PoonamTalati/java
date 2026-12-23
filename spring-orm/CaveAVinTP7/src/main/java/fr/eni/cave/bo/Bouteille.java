package fr.eni.cave.bo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name="CAV_BOTTLE")
public class Bouteille {
	
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		@Column(name="BOTTLLE_ID")
		private Integer id;
		
		@Column(name="NAME", nullable = false,unique = true, length = 250)
		private String nom;
		
		@Column(name="SPARKLING", nullable = true)
		private boolean petillant;
		
		@Column(name="VINTAGE", nullable = false,length = 100)
		private String millesime;
		
		@Column(name="QUANTITY", nullable = false)
		private int quantite;
		
		@Column(name="PRICE", nullable = false, precision = 2)
		private float prix;
		
		@ManyToOne(fetch = FetchType.LAZY)
		@JoinColumn(name="COLOR_ID")
		private Couleur couleur;
		
		@ManyToOne(fetch = FetchType.LAZY)
		@JoinColumn(name="REGION_ID")
		private Region region;
		
}
