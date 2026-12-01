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
@CrossOrigin(origins = {"http://localhost:8082", "http://127.0.0.1:8082", "http://192.168.100.132:8082"})
public class EquipeController {

    IEquipeService equipeService;

    @PostMapping("/add")
    public EquipeDTO addEquipe(@RequestBody EquipeDTO equipeDTO) {
        return EquipeDTO.fromEntity(equipeService.addEquipe(equipeDTO.toEntity()));
    }

    @PutMapping("/update")
    public EquipeDTO updateEquipe(@RequestBody EquipeDTO equipeDTO) {
        return EquipeDTO.fromEntity(equipeService.updateEquipe(equipeDTO.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public EquipeDTO getEquipeById(@PathVariable Long id) {
        return EquipeDTO.fromEntity(equipeService.getEquipeById(id));
    }

    @GetMapping("/all")
    public List<EquipeDTO> getAllEquipes() {
        return equipeService.getAllEquipes().stream()
                .map(EquipeDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<EquipeDTO> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId).stream()
                .map(EquipeDTO::fromEntity)
                .collect(Collectors.toList());
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public EquipeDTO assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return EquipeDTO.fromEntity(equipeService.assignEquipeToEntreprise(equipeId, entrepriseId));
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public EquipeDTO assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return EquipeDTO.fromEntity(equipeService.assignEquipeToProjet(equipeId, projetId));
    }
}