package tn.esprit.backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjetDetailleDTO {
    private Long id;
    private String description;
    private String technologie;
    private Double coutProvisoire;
    private LocalDate dateDebut;
    private Long projetId;

    public static ProjetDetailleDTO fromEntity(ProjetDetaille p) {
        if (p == null) return null;
        return new ProjetDetailleDTO(p.getId(), p.getDescription(), p.getTechnologie(),
                p.getCoutProvisoire(), p.getDateDebut(),
                p.getProjet() != null ? p.getProjet().getId() : null);
    }

    public ProjetDetaille toEntity() {
        ProjetDetaille p = new ProjetDetaille();
        p.setId(this.id);
        p.setDescription(this.description);
        p.setTechnologie(this.technologie);
        p.setCoutProvisoire(this.coutProvisoire);
        p.setDateDebut(this.dateDebut);
        return p;
    }
}