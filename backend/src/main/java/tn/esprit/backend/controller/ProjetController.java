package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dtos.ProjetDTO;
import tn.esprit.backend.service.IProjetService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
@CrossOrigin("http://localhost:8082")
public class ProjetController {

    IProjetService projetService;

    @PostMapping("/add")
    public ProjetDTO addProjet(@RequestBody ProjetDTO projetDTO) {
        tn.esprit.backend.entity.Projet projet = new tn.esprit.backend.entity.Projet();
        projet.setId(projetDTO.getId());
        projet.setNom(projetDTO.getNom());
        projet.setDescription(projetDTO.getDescription());
        projet.setBudget(projetDTO.getBudget());
        projet.setEntrepriseId(projetDTO.getEntrepriseId());
        tn.esprit.backend.entity.Projet saved = projetService.addProjet(projet);
        return new ProjetDTO(saved.getId(), saved.getNom(), saved.getDescription(), saved.getBudget(), saved.getEntreprise() != null ? saved.getEntreprise().getId() : null);
    }

    @PutMapping("/update")
    public ProjetDTO updateProjet(@RequestBody ProjetDTO projetDTO) {
        tn.esprit.backend.entity.Projet projet = new tn.esprit.backend.entity.Projet();
        projet.setId(projetDTO.getId());
        projet.setNom(projetDTO.getNom());
        projet.setDescription(projetDTO.getDescription());
        projet.setBudget(projetDTO.getBudget());
        projet.setEntrepriseId(projetDTO.getEntrepriseId());
        tn.esprit.backend.entity.Projet updated = projetService.updateProjet(projet);
        return new ProjetDTO(updated.getId(), updated.getNom(), updated.getDescription(), updated.getBudget(), updated.getEntreprise() != null ? updated.getEntreprise().getId() : null);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDTO getProjetById(@PathVariable Long id) {
        return projetService.getProjetById(id)
                .map(p -> new ProjetDTO(p.getId(), p.getNom(), p.getDescription(), p.getBudget(), p.getEntreprise() != null ? p.getEntreprise().getId() : null))
                .orElseThrow();
    }

    @GetMapping("/all")
    public List<ProjetDTO> getAllProjets() {
        return projetService.getAllProjets().stream()
                .map(p -> new ProjetDTO(p.getId(), p.getNom(), p.getDescription(), p.getBudget(), p.getEntreprise() != null ? p.getEntreprise().getId() : null))
                .collect(Collectors.toList());
    }
}