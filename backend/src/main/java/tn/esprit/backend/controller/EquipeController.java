package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dtos.EquipeDTO;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
@CrossOrigin("http://localhost:8082")
public class EquipeController {

    IEquipeService equipeService;

    @PostMapping("/add")
    public EquipeDTO addEquipe(@RequestBody EquipeDTO equipeDTO) {
        tn.esprit.backend.entity.Equipe equipe = new tn.esprit.backend.entity.Equipe();
        equipe.setId(equipeDTO.getId());
        equipe.setNom(equipeDTO.getNom());
        equipe.setSpecialite(equipeDTO.getSpecialite());
        // entreprise ID is set by the service or we just store the ID
        tn.esprit.backend.entity.Equipe saved = equipeService.addEquipe(equipe);
        return new EquipeDTO(saved.getId(), saved.getNom(), saved.getSpecialite(),
                saved.getEntreprise() != null ? saved.getEntreprise().getId() : null);
    }

    @PutMapping("/update")
    public EquipeDTO updateEquipe(@RequestBody EquipeDTO equipeDTO) {
        tn.esprit.backend.entity.Equipe equipe = new tn.esprit.backend.entity.Equipe();
        equipe.setId(equipeDTO.getId());
        equipe.setNom(equipeDTO.getNom());
        equipe.setSpecialite(equipeDTO.getSpecialite());
        tn.esprit.backend.entity.Equipe updated = equipeService.updateEquipe(equipe);
        return new EquipeDTO(updated.getId(), updated.getNom(), updated.getSpecialite(),
                updated.getEntreprise() != null ? updated.getEntreprise().getId() : null);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public EquipeDTO getEquipeById(@PathVariable Long id) {
        return equipeService.getEquipeById(id)
                .map(e -> new EquipeDTO(e.getId(), e.getNom(), e.getSpecialite(),
                        e.getEntreprise() != null ? e.getEntreprise().getId() : null))
                .orElseThrow();
    }

    @GetMapping("/all")
    public List<EquipeDTO> getAllEquipes() {
        return equipeService.getAllEquipes().stream()
                .map(e -> new EquipeDTO(e.getId(), e.getNom(), e.getSpecialite(),
                        e.getEntreprise() != null ? e.getEntreprise().getId() : null))
                .collect(Collectors.toList());
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<EquipeDTO> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId).stream()
                .map(e -> new EquipeDTO(e.getId(), e.getNom(), e.getSpecialite(),
                        e.getEntreprise() != null ? e.getEntreprise().getId() : null))
                .collect(Collectors.toList());
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public EquipeDTO assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return equipeService.assignEquipeToEntreprise(equipeId, entrepriseId)
                .map(e -> new EquipeDTO(e.getId(), e.getNom(), e.getSpecialite(),
                        e.getEntreprise() != null ? e.getEntreprise().getId() : null))
                .orElseThrow();
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public EquipeDTO assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return equipeService.assignEquipeToProjet(equipeId, projetId)
                .map(e -> new EquipeDTO(e.getId(), e.getNom(), e.getSpecialite(),
                        e.getEntreprise() != null ? e.getEntreprise().getId() : null))
                .orElseThrow();
    }
}