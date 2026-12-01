package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProjetServiceImplTest {

    private final ProjetRepository repository = mock(ProjetRepository.class);
    private final ProjetServiceImpl service = new ProjetServiceImpl(repository);

    @Test
    void addAndUpdateDelegateToSave() {
        Projet projet = Projet.builder().id(1L).sujet("P1").build();
        when(repository.save(projet)).thenReturn(projet);

        assertSame(projet, service.addProjet(projet));
        assertSame(projet, service.updateProjet(projet));
        verify(repository, times(2)).save(projet);
    }

    @Test
    void getByIdFoundAndMissing() {
        Projet projet = Projet.builder().id(1L).sujet("P1").build();
        when(repository.findById(1L)).thenReturn(Optional.of(projet));
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertSame(projet, service.getProjetById(1L));
        assertNull(service.getProjetById(99L));
    }

    @Test
    void getAllAndDelete() {
        Projet projet = Projet.builder().sujet("P1").build();
        when(repository.findAll()).thenReturn(List.of(projet));

        assertEquals(List.of(projet), service.getAllProjets());
        service.deleteProjet(7L);
        verify(repository).deleteById(7L);
    }
}