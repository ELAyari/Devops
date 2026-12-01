package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EquipeServiceImplTest {

    private final EquipeRepository equipeRepository = mock(EquipeRepository.class);
    private final EntrepriseRepository entrepriseRepository = mock(EntrepriseRepository.class);
    private final ProjetRepository projetRepository = mock(ProjetRepository.class);
    private final EquipeServiceImpl service = new EquipeServiceImpl(equipeRepository, entrepriseRepository, projetRepository);

    @Test
    void addAndUpdateDelegateToSave() {
        Equipe equipe = Equipe.builder().nom("Dev").build();
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, service.addEquipe(equipe));
        assertSame(equipe, service.updateEquipe(equipe));
        verify(equipeRepository, org.mockito.Mockito.times(2)).save(equipe);
    }

    @Test
    void getByIdAndFindAll() {
        Equipe equipe = Equipe.builder().id(1L).nom("Dev").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());
        when(equipeRepository.findAll()).thenReturn(List.of(equipe));

        assertSame(equipe, service.getEquipeById(1L));
        assertNull(service.getEquipeById(99L));
        assertEquals(List.of(equipe), service.getAllEquipes());
    }

    @Test
    void findByEntrepriseAndDelete() {
        Equipe equipe = Equipe.builder().nom("Dev").build();
        when(equipeRepository.findByEntrepriseId(3L)).thenReturn(List.of(equipe));

        assertEquals(List.of(equipe), service.getEquipesByEntreprise(3L));
        service.deleteEquipe(2L);
        verify(equipeRepository).deleteById(2L);
    }

    @Test
    void assignEquipeToEntreprise() {
        Equipe equipe = Equipe.builder().id(1L).nom("Dev").build();
        Entreprise entreprise = Entreprise.builder().id(2L).nom("ESPRIT").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = service.assignEquipeToEntreprise(1L, 2L);

        assertSame(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet() {
        Equipe equipe = Equipe.builder().id(1L).nom("Dev").build();
        equipe.setProjets(new ArrayList<>());
        Projet projet = Projet.builder().id(5L).sujet("P1").build();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(5L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = service.assignEquipeToProjet(1L, 5L);

        assertTrue(result.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }
}