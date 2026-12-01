package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dtos.EntrepriseDTO;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
@CrossOrigin("http://localhost:8082")
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public EntrepriseDTO addEntreprise(@RequestBody EntrepriseDTO entrepriseDTO) {
        tn.esprit.backend.entity.Entreprise entreprise = new tn.esprit.backend.entity.Entreprise();
        entreprise.setId(entrepriseDTO.getId());
        entreprise.setNom(entrepriseDTO.getNom());
        entreprise.setAdresse(entrepriseDTO.getAdresse());
        tn.esprit.backend.entity.Entreprise saved = entrepriseService.addEntreprise(entreprise);
        return new EntrepriseDTO(saved.getId(), saved.getNom(), saved.getAdresse());
    }

    @PutMapping("/update")
    public EntrepriseDTO updateEntreprise(@RequestBody EntrepriseDTO entrepriseDTO) {
        tn.esprit.backend.entity.Entreprise entreprise = new tn.esprit.backend.entity.Entreprise();
        entreprise.setId(entrepriseDTO.getId());
        entreprise.setNom(entrepriseDTO.getNom());
        entreprise.setAdresse(entrepriseDTO.getAdresse());
        tn.esprit.backend.entity.Entreprise updated = entrepriseService.updateEntreprise(entreprise);
        return new EntrepriseDTO(updated.getId(), updated.getNom(), updated.getAdresse());
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public EntrepriseDTO getEntrepriseById(@PathVariable Long id) {
        return entrepriseService.getEntrepriseById(id)
                .map(e -> new EntrepriseDTO(e.getId(), e.getNom(), e.getAdresse()))
                .orElseThrow();
    }

    @GetMapping("/all")
    public List<EntrepriseDTO> getAllEntreprises() {
        return entrepriseService.getAllEntreprises().stream()
                .map(e -> new EntrepriseDTO(e.getId(), e.getNom(), e.getAdresse()))
                .collect(Collectors.toList());
    }
}