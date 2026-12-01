package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dtos.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EntrepriseControllerTest {

    private final IEntrepriseService service = mock(IEntrepriseService.class);
    private final EntrepriseController controller = new EntrepriseController(service);

    @Test
    void addAndUpdateMapToDto() {
        Entreprise entity = Entreprise.builder().id(1L).nom("ESPRIT").adresse("Tunis").build();
        when(service.addEntreprise(any())).thenReturn(entity);
        when(service.updateEntreprise(any())).thenReturn(entity);

        EntrepriseDTO dto = new EntrepriseDTO(null, "ESPRIT", "Tunis");
        assertEquals(new EntrepriseDTO(1L, "ESPRIT", "Tunis"), controller.addEntreprise(dto));
        assertEquals(new EntrepriseDTO(1L, "ESPRIT", "Tunis"), controller.updateEntreprise(dto));
    }

    @Test
    void getAllAndGetById() {
        Entreprise entity = Entreprise.builder().id(1L).nom("ESPRIT").adresse("Tunis").build();
        when(service.getAllEntreprises()).thenReturn(List.of(entity));
        when(service.getEntrepriseById(1L)).thenReturn(entity);
        when(service.getEntrepriseById(99L)).thenReturn(null);

        assertEquals(List.of(new EntrepriseDTO(1L, "ESPRIT", "Tunis")), controller.getAllEntreprises());
        assertEquals(new EntrepriseDTO(1L, "ESPRIT", "Tunis"), controller.getEntrepriseById(1L));
        assertNull(controller.getEntrepriseById(99L));
    }

    @Test
    void deleteDelegates() {
        controller.deleteEntreprise(5L);
        verify(service).deleteEntreprise(5L);
    }
}