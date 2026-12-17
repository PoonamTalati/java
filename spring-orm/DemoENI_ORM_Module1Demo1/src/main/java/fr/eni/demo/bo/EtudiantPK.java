package fr.eni.demo.bo;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data

public class EtudiantPK  implements Serializable{
	private static final long serialVersionUID = 1L;
	private String email;
	private String immatriculation;

}
