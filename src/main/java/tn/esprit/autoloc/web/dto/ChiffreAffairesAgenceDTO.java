package tn.esprit.autoloc.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChiffreAffairesAgenceDTO {
    private Long idAgence;
    private String nomAgence;
    private BigDecimal chiffreAffaires;
}
