package com.dsi.backresidence.controller;

import com.dsi.backresidence.dto.ResidentDTO;
import com.dsi.backresidence.entities.Resident;
import com.dsi.backresidence.service.ResidentService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/residents")
@CrossOrigin(origins = "*", maxAge = 3600)
public class ResidentController {

    @Autowired
    private ResidentService residentService;

    @Autowired
    private ModelMapper modelMapper;

    @PostMapping
    public ResponseEntity<?> ajouterResident(@Valid @RequestBody ResidentDTO residentDTO) {
        try {
            Resident resident = residentService.ajouterResident(residentDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(resident);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de l'ajout du résident");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> modifierResident(
            @PathVariable Long id,
            @Valid @RequestBody ResidentDTO residentDTO) {
        try {
            Resident resident = residentService.modifierResident(id, residentDTO);
            return ResponseEntity.ok(resident);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerResident(@PathVariable Long id) {
        try {
            residentService.supprimerResident(id);
            return ResponseEntity.ok("Résident supprimé avec succès");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenirResident(@PathVariable Long id) {
        try {
            Resident resident = residentService.obtenirResident(id);
            return ResponseEntity.ok(resident);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Resident>> obtenirTousLesResidents() {
        List<Resident> residents = residentService.obtenirTousLesResidents();
        return ResponseEntity.ok(residents);
    }

    @PostMapping("/{residentId}/appartement/{appartementId}")
    public ResponseEntity<?> associerAppartement(
            @PathVariable Long residentId,
            @PathVariable Long appartementId) {
        try {
            Resident resident = residentService.associerResidentAAppartement(residentId, appartementId);
            return ResponseEntity.ok(resident);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de l'association");
        }
    }
}