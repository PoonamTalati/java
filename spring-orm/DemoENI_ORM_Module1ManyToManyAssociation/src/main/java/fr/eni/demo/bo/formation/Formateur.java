package fr.eni.demo.bo.formation;

import java.util.ArrayList;
import java.util.List;

import fr.eni.demo.bo.Employe;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import net.bytebuddy.implementation.bind.MethodDelegationBinder.BindingResolver.Unique;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString(callSuper = true)
@Entity
@DiscriminatorValue(value = "F")
public class Formateur extends Employe{
	
	private String numPortable;
	@Column(name="COMPUTER_SCIENCE_COURSE", nullable = true, length = 100, unique=true)
	private String filiere;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name="COMPUTER_COURSE_PROVIDED",
	joinColumns = {@JoinColumn(name="TRAINER_ID")},
	inverseJoinColumns = {@JoinColumn(name="COMPUTER_COURSE_ID")})
	@ToString.Exclude

	
	public @Builder.Default List<Cours> CoursDispenses =new ArrayList<>();
	
	
}
