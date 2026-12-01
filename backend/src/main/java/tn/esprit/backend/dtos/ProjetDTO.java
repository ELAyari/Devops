package tn.esprit.backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.backend.entity.Projet;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjetDTO {
    private Long id;
    private String sujet;
    private Long entrepriseId;

    public static ProjetDTO fromEntity(Projet p) {
        if (p == null) return null;
        return new ProjetDTO(p.getId(), p.getSujet(), null);
    }

    public Projet toEntity() {
        Projet p = new Projet();
        p.setId(this.id);
        p.setSujet(this.sujet);
        return p;
    }
}