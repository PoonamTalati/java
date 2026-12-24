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
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
		@NotBlank(message = "{bottle.name.blank-error}")
		@Size(max = 250, message = "{bottle.name.size-error}")
		private String nom;
		
		@Column(name="SPARKLING", nullable = true)
		private boolean petillant;
		
		@Column(name="VINTAGE", nullable = false,length = 100)
		@Size(max = 100, message = "{bottle.vintage.size-error}")
		private String millesime;
		
		@Column(name="QUANTITY", nullable = false)
		@Min(value = 1, message = "{bottle.price.min-error}")
		private int quantite;
		
		@Column(name="PRICE", nullable = false, precision = 2)
		@Min(value = 1, message = "{bottle.quantity.min-error}")
		private float prix;
		
		@ManyToOne(fetch = FetchType.LAZY)
		@JoinColumn(name="COLOR_ID")
		@NotNull(message = "{bottle.color.not-null}")
		private Couleur couleur;
		
		@ManyToOne(fetch = FetchType.LAZY)
		@JoinColumn(name="REGION_ID")
		@NotNull(message = "{bottle.region.not-null}")
		private Region region;
		
}
