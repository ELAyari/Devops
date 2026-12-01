package tn.esprit.backend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tn.esprit.backend.entity.Entreprise;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EntrepriseDTO {
    private Long id;
    private String nom;
    private String adresse;

    public static EntrepriseDTO fromEntity(Entreprise e) {
        if (e == null) return null;
        return new EntrepriseDTO(e.getId(), e.getNom(), e.getAdresse());
    }

    public Entreprise toEntity() {
        Entreprise e = new Entreprise();
        e.setId(this.id);
        e.setNom(this.nom);
        e.setAdresse(this.adresse);
        return e;
    }
}