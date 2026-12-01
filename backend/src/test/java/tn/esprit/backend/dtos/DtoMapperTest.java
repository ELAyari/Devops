package tn.esprit.backend.dtos;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class DtoMapperTest {

    @Test
    void entrepriseMapping() {
        Entreprise e = Entreprise.builder().id(1L).nom("ESPRIT").adresse("Tunis").build();

        EntrepriseDTO dto = EntrepriseDTO.fromEntity(e);
        assertEquals(1L, dto.getId());
        assertEquals("ESPRIT", dto.getNom());
        assertEquals("Tunis", dto.getAdresse());

        Entreprise back = dto.toEntity();
        assertEquals(e.getId(), back.getId());
        assertEquals(e.getNom(), back.getNom());
        assertEquals(e.getAdresse(), back.getAdresse());

        assertNull(EntrepriseDTO.fromEntity(null));
    }

    @Test
    void equipeMappingWithAndWithoutEntreprise() {
        Equipe e = Equipe.builder().id(1L).nom("Dev").specialite("Java")
                .entreprise(Entreprise.builder().id(2L).build()).build();

        EquipeDTO dto = EquipeDTO.fromEntity(e);
        assertEquals(2L, dto.getEntrepriseId());
        assertEquals("Dev", dto.toEntity().getNom());

        Equipe noEntreprise = Equipe.builder().id(3L).nom("Ops").build();
        assertNull(EquipeDTO.fromEntity(noEntreprise).getEntrepriseId());
        assertNull(EquipeDTO.fromEntity(null));
    }

    @Test
    void projetMapping() {
        Projet p = Projet.builder().id(1L).sujet("P1").build();

        ProjetDTO dto = ProjetDTO.fromEntity(p);
        assertEquals(1L, dto.getId());
        assertEquals("P1", dto.getSujet());
        assertNull(dto.getEntrepriseId());
        assertEquals("P1", dto.toEntity().getSujet());
        assertNull(ProjetDTO.fromEntity(null));
    }

    @Test
    void projetDetailleMappingWithAndWithoutProjet() {
        LocalDate date = LocalDate.of(2026, 1, 1);
        ProjetDetaille p = ProjetDetaille.builder().id(1L).description("D1").technologie("Java")
                .coutProvisoire(1000.0).dateDebut(date)
                .projet(Projet.builder().id(5L).build()).build();

        ProjetDetailleDTO dto = ProjetDetailleDTO.fromEntity(p);
        assertEquals(5L, dto.getProjetId());
        assertEquals(date, dto.getDateDebut());
        assertEquals("D1", dto.toEntity().getDescription());

        ProjetDetaille noProjet = ProjetDetaille.builder().id(2L).description("D2").build();
        assertNull(ProjetDetailleDTO.fromEntity(noProjet).getProjetId());
        assertNull(ProjetDetailleDTO.fromEntity(null));
    }
}