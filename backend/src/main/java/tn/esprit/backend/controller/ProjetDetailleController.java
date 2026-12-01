package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.dtos.ProjetDetailleDTO;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
@CrossOrigin("http://localhost:8082")
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetailleDTO addProjetDetaille(@RequestBody ProjetDetailleDTO projetDetailleDTO) {
        tn.esprit.backend.entity.ProjetDetaille projetDetaille = new tn.esprit.backend.entity.ProjetDetaille();
        projetDetaille.setId(projetDetailleDTO.getId());
        projetDetaille.setTitre(projetDetailleDTO.getTitre());
        projetDetaille.setDescription(projetDetailleDTO.getDescription());
        projetDetaille.setDateDebut(projetDetailleDTO.getDateDebut());
        projetDetaille.setDateFin(projetDetailleDTO.getDateFin());
        projetDetaille.setProjetId(projetDetailleDTO.getProjetId());
        tn.esprit.backend.entity.ProjetDetaille saved = projetDetailleService.addProjetDetaille(projetDetaille);
        return new ProjetDetailleDTO(saved.getId(), saved.getTitre(), saved.getDescription(), saved.getDateDebut(), saved.getDateFin(), saved.getProjet() != null ? saved.getProjet().getId() : null);
    }

    @PutMapping("/update")
    public ProjetDetailleDTO updateProjetDetaille(@RequestBody ProjetDetailleDTO projetDetailleDTO) {
        tn.esprit.backend.entity.ProjetDetaille projetDetaille = new tn.esprit.backend.entity.ProjetDetaille();
        projetDetaille.setId(projetDetailleDTO.getId());
        projetDetaille.setTitre(projetDetailleDTO.getTitre());
        projetDetaille.setDescription(projetDetailleDTO.getDescription());
        projetDetaille.setDateDebut(projetDetailleDTO.getDateDebut());
        projetDetaille.setDateFin(projetDetailleDTO.getDateFin());
        projetDetaille.setProjetId(projetDetailleDTO.getProjetId());
        tn.esprit.backend.entity.ProjetDetaille updated = projetDetailleService.updateProjetDetaille(projetDetaille);
        return new ProjetDetailleDTO(updated.getId(), updated.getTitre(), updated.getDescription(), updated.getDateDebut(), updated.getDateFin(), updated.getProjet() != null ? updated.getProjet().getId() : null);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetailleDTO getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id)
                .map(p -> new ProjetDetailleDTO(p.getId(), p.getTitre(), p.getDescription(), p.getDateDebut(), p.getDateFin(), p.getProjet() != null ? p.getProjet().getId() : null))
                .orElseThrow();
    }

    @GetMapping("/all")
    public List<ProjetDetailleDTO> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles().stream()
                .map(p -> new ProjetDetailleDTO(p.getId(), p.getTitre(), p.getDescription(), p.getDateDebut(), p.getDateFin(), p.getProjet() != null ? p.getProjet().getId() : null))
                .collect(Collectors.toList());
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetailleDTO> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId).stream()
                .map(p -> new ProjetDetailleDTO(p.getId(), p.getTitre(), p.getDescription(), p.getDateDebut(), p.getDateFin(), p.getProjet() != null ? p.getProjet().getId() : null))
                .collect(Collectors.toList());
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetailleDTO assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId)
                .map(p -> new ProjetDetailleDTO(p.getId(), p.getTitre(), p.getDescription(), p.getDateDebut(), p.getDateFin(), p.getProjet() != null ? p.getProjet().getId() : null))
                .orElseThrow();
    }
}