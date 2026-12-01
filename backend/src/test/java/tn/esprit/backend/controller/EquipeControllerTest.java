package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dtos.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EquipeControllerTest {

    private final IEquipeService service = mock(IEquipeService.class);
    private final EquipeController controller = new EquipeController(service);

    private Equipe sample() {
        return Equipe.builder().id(1L).nom("Dev").specialite("Java")
                .entreprise(Entreprise.builder().id(2L).nom("ESPRIT").build()).build();
    }

    @Test
    void addAndUpdateMapToDto() {
        when(service.addEquipe(any())).thenReturn(sample());
        when(service.updateEquipe(any())).thenReturn(sample());
        EquipeDTO dto = new EquipeDTO(null, "Dev", "Java", 2L);

        assertEquals(new EquipeDTO(1L, "Dev", "Java", 2L), controller.addEquipe(dto));
        assertEquals(new EquipeDTO(1L, "Dev", "Java", 2L), controller.updateEquipe(dto));
    }

    @Test
    void getByIdGetAllAndByEntreprise() {
        when(service.getEquipeById(1L)).thenReturn(sample());
        when(service.getEquipeById(99L)).thenReturn(null);
        when(service.getAllEquipes()).thenReturn(List.of(sample()));
        when(service.getEquipesByEntreprise(2L)).thenReturn(List.of(sample()));

        assertEquals(new EquipeDTO(1L, "Dev", "Java", 2L), controller.getEquipeById(1L));
        assertNull(controller.getEquipeById(99L));
        assertEquals(List.of(new EquipeDTO(1L, "Dev", "Java", 2L)), controller.getAllEquipes());
        assertEquals(List.of(new EquipeDTO(1L, "Dev", "Java", 2L)), controller.getEquipesByEntreprise(2L));
    }

    @Test
    void assignEndpointsAndDelete() {
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(sample());
        when(service.assignEquipeToProjet(1L, 5L)).thenReturn(sample());

        assertEquals(new EquipeDTO(1L, "Dev", "Java", 2L), controller.assignEquipeToEntreprise(1L, 2L));
        assertEquals(new EquipeDTO(1L, "Dev", "Java", 2L), controller.assignEquipeToProjet(1L, 5L));
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }
}