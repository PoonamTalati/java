package fr.eni.demo.bo.formation;

import fr.eni.demo.bo.Employe;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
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
@Table(name="SCHOOL_BUSINESS_OFFICER")
public class ChargeRelationsEcoleEntreprises extends Employe{
		
	@Column(name="OFFICE_PHONE_NUMBER", length = 12)
	private String numeroBureau;
		
}
