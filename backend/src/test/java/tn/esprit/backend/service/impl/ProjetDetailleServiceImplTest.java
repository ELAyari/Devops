package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ProjetDetailleServiceImplTest {

    private final ProjetDetailleRepository detailRepository = mock(ProjetDetailleRepository.class);
    private final ProjetRepository projetRepository = mock(ProjetRepository.class);
    private final ProjetDetailleServiceImpl service = new ProjetDetailleServiceImpl(detailRepository, projetRepository);

    @Test
    void addAndUpdateDelegateToSave() {
        ProjetDetaille detail = ProjetDetaille.builder().id(1L).description("D1").build();
        when(detailRepository.save(detail)).thenReturn(detail);

        assertSame(detail, service.addProjetDetaille(detail));
        assertSame(detail, service.updateProjetDetaille(detail));
        verify(detailRepository, times(2)).save(detail);
    }

    @Test
    void getByIdFoundAndMissing() {
        ProjetDetaille detail = ProjetDetaille.builder().id(1L).description("D1").build();
        when(detailRepository.findById(1L)).thenReturn(Optional.of(detail));
        when(detailRepository.findById(99L)).thenReturn(Optional.empty());

        assertSame(detail, service.getProjetDetailleById(1L));
        assertNull(service.getProjetDetailleById(99L));
    }

    @Test
    void getAllFindByProjetAndDelete() {
        ProjetDetaille detail = ProjetDetaille.builder().description("D1").dateDebut(LocalDate.of(2026, 1, 1)).build();
        when(detailRepository.findAll()).thenReturn(List.of(detail));
        when(detailRepository.findByProjetId(5L)).thenReturn(List.of(detail));

        assertEquals(List.of(detail), service.getAllProjetsDetailles());
        assertEquals(List.of(detail), service.getProjetDetaillesByProjet(5L));
        service.deleteProjetDetaille(7L);
        verify(detailRepository).deleteById(7L);
    }

    @Test
    void assignDetailToProjet() {
        ProjetDetaille detail = ProjetDetaille.builder().id(1L).description("D1").build();
        Projet projet = Projet.builder().id(5L).sujet("P1").build();
        when(detailRepository.findById(1L)).thenReturn(Optional.of(detail));
        when(projetRepository.findById(5L)).thenReturn(Optional.of(projet));
        when(detailRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result = service.assignProjetDetailleToProjet(1L, 5L);

        assertSame(projet, result.getProjet());
        verify(detailRepository).save(detail);
    }
}