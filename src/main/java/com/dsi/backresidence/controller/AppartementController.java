package com.dsi.backresidence.controller;

import com.dsi.backresidence.dto.AppartementDTO;
import com.dsi.backresidence.entities.Appartement;
import com.dsi.backresidence.entities.Resident;
import com.dsi.backresidence.service.AppartementService;
import com.dsi.backresidence.service.AppartementServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appartements")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AppartementController {

    @Autowired
    private AppartementServiceImpl appartementService;

    @PostMapping
    public ResponseEntity<?> creerAppartement(@Valid @RequestBody AppartementDTO appartementDTO) {
        try {
            Appartement appartement = appartementService.creerAppartement(appartementDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(appartement);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la création de l'appartement");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> modifierAppartement(
            @PathVariable Long id,
            @Valid @RequestBody AppartementDTO appartementDTO) {
        try {
            Appartement appartement = appartementService.modifierAppartement(id, appartementDTO);
            return ResponseEntity.ok(appartement);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerAppartement(@PathVariable Long id) {
        try {
            appartementService.supprimerAppartement(id);
            return ResponseEntity.ok("Appartement supprimé avec succès");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la suppression");
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenirAppartement(@PathVariable Long id) {
        try {
            Appartement appartement = appartementService.obtenirAppartement(id);
            return ResponseEntity.ok(appartement);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Appartement>> obtenirTousLesAppartements() {
        List<Appartement> appartements = appartementService.obtenirTousLesAppartements();
        return ResponseEntity.ok(appartements);
    }

    @GetMapping("/libres")
    public ResponseEntity<List<Appartement>> obtenirAppartementsLibres() {
        List<Appartement> appartements = appartementService.obtenirAppartementsLibres();
        return ResponseEntity.ok(appartements);
    }

    @GetMapping("/occupes")
    public ResponseEntity<List<Appartement>> obtenirAppartementsOccupes() {
        List<Appartement> appartements = appartementService.obtenirAppartementsOccupes();
        return ResponseEntity.ok(appartements);
    }

    @GetMapping("/{id}/residents")
    public ResponseEntity<?> obtenirResidentsAppartement(@PathVariable Long id) {
        try {
            List<Resident> residents = appartementService.obtenirResidentsAppartement(id);
            return ResponseEntity.ok(residents);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ✅ NOUVEAU : Obtenir les appartements d'une résidence
    @GetMapping("/residence/{residenceId}")
    public ResponseEntity<?> obtenirAppartementsParResidence(@PathVariable Long residenceId) {
        try {
            List<Appartement> appartements = appartementService.obtenirAppartementsParResidence(residenceId);
            return ResponseEntity.ok(appartements);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}