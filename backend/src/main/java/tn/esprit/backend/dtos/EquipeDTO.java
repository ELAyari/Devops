package tn.esprit.backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.backend.entity.Equipe;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EquipeDTO {
    private Long id;
    private String nom;
    private String specialite;
    private Long entrepriseId;

    public static EquipeDTO fromEntity(Equipe e) {
        if (e == null) return null;
        return new EquipeDTO(e.getId(), e.getNom(), e.getSpecialite(),
                e.getEntreprise() != null ? e.getEntreprise().getId() : null);
    }

    public Equipe toEntity() {
        Equipe e = new Equipe();
        e.setId(this.id);
        e.setNom(this.nom);
        e.setSpecialite(this.specialite);
        return e;
    }
}