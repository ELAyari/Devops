package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dtos.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProjetDetailleControllerTest {

    private final IProjetDetailleService service = mock(IProjetDetailleService.class);
    private final ProjetDetailleController controller = new ProjetDetailleController(service);

    private ProjetDetaille sample() {
        return ProjetDetaille.builder().id(1L).description("D1").technologie("Java")
                .coutProvisoire(1000.0).dateDebut(LocalDate.of(2026, 1, 1))
                .projet(Projet.builder().id(5L).sujet("P1").build()).build();
    }

    private ProjetDetailleDTO expected() {
        return new ProjetDetailleDTO(1L, "D1", "Java", 1000.0, LocalDate.of(2026, 1, 1), 5L);
    }

    @Test
    void addAndUpdateMapToDto() {
        when(service.addProjetDetaille(any())).thenReturn(sample());
        when(service.updateProjetDetaille(any())).thenReturn(sample());
        ProjetDetailleDTO dto = new ProjetDetailleDTO(null, "D1", "Java", 1000.0, LocalDate.of(2026, 1, 1), 5L);

        assertEquals(expected(), controller.addProjetDetaille(dto));
        assertEquals(expected(), controller.updateProjetDetaille(dto));
    }

    @Test
    void getByIdGetAllAndByProjet() {
        when(service.getProjetDetailleById(1L)).thenReturn(sample());
        when(service.getProjetDetailleById(99L)).thenReturn(null);
        when(service.getAllProjetsDetailles()).thenReturn(List.of(sample()));
        when(service.getProjetDetaillesByProjet(5L)).thenReturn(List.of(sample()));

        assertEquals(expected(), controller.getProjetDetailleById(1L));
        assertNull(controller.getProjetDetailleById(99L));
        assertEquals(List.of(expected()), controller.getAllProjetsDetailles());
        assertEquals(List.of(expected()), controller.getProjetDetaillesByProjet(5L));
    }

    @Test
    void assignAndDelete() {
        when(service.assignProjetDetailleToProjet(1L, 5L)).thenReturn(sample());

        assertEquals(expected(), controller.assignProjetDetailleToProjet(1L, 5L));
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }
}