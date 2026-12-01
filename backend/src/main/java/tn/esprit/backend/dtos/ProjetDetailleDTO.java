package tn.esprit.backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjetDetailleDTO {
    private Long id;
    private String titre;
    private String description;
    private String dateDebut;
    private String dateFin;
    private Long projetId;
}