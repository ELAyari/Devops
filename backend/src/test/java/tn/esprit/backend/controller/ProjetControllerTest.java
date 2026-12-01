package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dtos.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProjetControllerTest {

    private final IProjetService service = mock(IProjetService.class);
    private final ProjetController controller = new ProjetController(service);

    @Test
    void addAndUpdateMapToDto() {
        Projet entity = Projet.builder().id(1L).sujet("P1").build();
        when(service.addProjet(any())).thenReturn(entity);
        when(service.updateProjet(any())).thenReturn(entity);

        ProjetDTO dto = new ProjetDTO(null, "P1", null);
        assertEquals(new ProjetDTO(1L, "P1", null), controller.addProjet(dto));
        assertEquals(new ProjetDTO(1L, "P1", null), controller.updateProjet(dto));
    }

    @Test
    void getByIdAndGetAll() {
        Projet entity = Projet.builder().id(1L).sujet("P1").build();
        when(service.getProjetById(1L)).thenReturn(entity);
        when(service.getProjetById(99L)).thenReturn(null);
        when(service.getAllProjets()).thenReturn(List.of(entity));

        assertEquals(new ProjetDTO(1L, "P1", null), controller.getProjetById(1L));
        assertNull(controller.getProjetById(99L));
        assertEquals(List.of(new ProjetDTO(1L, "P1", null)), controller.getAllProjets());
    }

    @Test
    void deleteDelegates() {
        controller.deleteProjet(5L);
        verify(service).deleteProjet(5L);
    }
}