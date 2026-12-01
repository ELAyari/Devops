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
@CrossOrigin(originPatterns = "http://*:8082")
public class ProjetController {

    IProjetService projetService;

    @PostMapping("/add")
    public ProjetDTO addProjet(@RequestBody ProjetDTO projetDTO) {
        return ProjetDTO.fromEntity(projetService.addProjet(projetDTO.toEntity()));
    }

    @PutMapping("/update")
    public ProjetDTO updateProjet(@RequestBody ProjetDTO projetDTO) {
        return ProjetDTO.fromEntity(projetService.updateProjet(projetDTO.toEntity()));
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDTO getProjetById(@PathVariable Long id) {
        return ProjetDTO.fromEntity(projetService.getProjetById(id));
    }

    @GetMapping("/all")
    public List<ProjetDTO> getAllProjets() {
        return projetService.getAllProjets().stream()
                .map(ProjetDTO::fromEntity)
                .collect(Collectors.toList());
    }
}