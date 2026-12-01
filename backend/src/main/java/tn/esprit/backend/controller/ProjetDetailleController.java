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
@CrossOrigin(origins = {"http://localhost:8082", "http://127.0.0.1:8082", "http://192.168.100.132:8082"})
public class ProjetDetailleController {

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    public ProjetDetailleDTO addProjetDetaille(@RequestBody ProjetDetailleDTO projetDetailleDTO) {
        return ProjetDetailleDTO.fromEntity(projetDetailleService.addProjetDetaille(projetDetailleDTO.toEntity()));
    }

    @PutMapping("/update")
    public ProjetDetailleDTO updateProjetDetaille(@RequestBody ProjetDetailleDTO projetDetailleDTO) {
        return ProjetDetailleDTO.fromEntity(projetDetailleService.updateProjetDetaille(projetDetailleDTO.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetailleDTO getProjetDetailleById(@PathVariable Long id) {
        return ProjetDetailleDTO.fromEntity(projetDetailleService.getProjetDetailleById(id));
    }

    @GetMapping("/all")
    public List<ProjetDetailleDTO> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles().stream()
                .map(ProjetDetailleDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetailleDTO> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId).stream()
                .map(ProjetDetailleDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetailleDTO assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return ProjetDetailleDTO.fromEntity(projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId));
    }
}