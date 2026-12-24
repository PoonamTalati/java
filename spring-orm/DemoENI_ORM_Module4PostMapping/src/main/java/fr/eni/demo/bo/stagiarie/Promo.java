package fr.eni.demo.bo.stagiarie;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

@Entity
@Table(name="STUDENT_CLASS")
public class Promo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name="PROMO_NAME", nullable = false, length = 100)
	private String nom;
	
	@EqualsAndHashCode.Exclude
	@OneToMany(mappedBy = "promo",cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
	private	@Builder.Default List<EtudiantEni> etudiantList=new ArrayList<>();
	
}
