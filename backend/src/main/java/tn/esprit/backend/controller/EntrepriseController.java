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
@CrossOrigin(origins = {"http://localhost:8082", "http://127.0.0.1:8082", "http://192.168.100.132:8082"})
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    public EntrepriseDTO addEntreprise(@RequestBody EntrepriseDTO entrepriseDTO) {
        return EntrepriseDTO.fromEntity(entrepriseService.addEntreprise(entrepriseDTO.toEntity()));
    }

    @PutMapping("/update")
    public EntrepriseDTO updateEntreprise(@RequestBody EntrepriseDTO entrepriseDTO) {
        return EntrepriseDTO.fromEntity(entrepriseService.updateEntreprise(entrepriseDTO.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public EntrepriseDTO getEntrepriseById(@PathVariable Long id) {
        return EntrepriseDTO.fromEntity(entrepriseService.getEntrepriseById(id));
    }

    @GetMapping("/all")
    public List<EntrepriseDTO> getAllEntreprises() {
        return entrepriseService.getAllEntreprises().stream()
                .map(EntrepriseDTO::fromEntity)
                .collect(Collectors.toList());
    }
}