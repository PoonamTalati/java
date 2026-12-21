package fr.eni.demo.bo.formation;

import fr.eni.demo.bo.Employe;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;


@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
@Entity
@DiscriminatorValue(value = "C")
public class ChargeRelationsEcoleEntreprises extends Employe{
		
	@Column(name="OFFICE_PHONE_NUMBER", length = 12)
	private String numeroBureau;
		
}
