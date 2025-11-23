package com.dsi.backresidence.service;

import com.dsi.backresidence.dto.ResidentDTO;
import com.dsi.backresidence.entities.Appartement;
import com.dsi.backresidence.entities.Resident;

import com.dsi.backresidence.exception.ResourceNotFoundException;
import com.dsi.backresidence.repository.AppartementRepository;
import com.dsi.backresidence.repository.ResidentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class ResidentServiceImpl implements ResidentService {

    @Autowired
    private ResidentRepository residentRepository;

    @Autowired
    private AppartementRepository appartementRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public Resident ajouterResident(ResidentDTO residentDTO) {
        // Validation: email unique
        if (residentRepository.findByEmail(residentDTO.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email déjà utilisé");
        }

        Resident resident = modelMapper.map(residentDTO, Resident.class);
        resident.setDateEntree(LocalDate.now());
        return residentRepository.save(resident);
    }

    @Override
    public Resident modifierResident(Long id, ResidentDTO residentDTO) {
        Resident resident = residentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Résident non trouvé"));

        resident.setNom(residentDTO.getNom());
        resident.setPrenom(residentDTO.getPrenom());
        resident.setTelephone(residentDTO.getTelephone());
        resident.setDateNaissance(residentDTO.getDateNaissance());

        return residentRepository.save(resident);
    }

    @Override
    public void supprimerResident(Long id) {
        Resident resident = residentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Résident non trouvé"));

        if (resident.getAppartement() != null) {
            resident.getAppartement().getResidents().remove(resident);
            resident.getAppartement().mettreAJourEtat();
        }

        residentRepository.delete(resident);
    }

    @Override
    public Resident associerResidentAAppartement(Long residentId, Long appartementId) {
        Resident resident = residentRepository.findById(residentId)
                .orElseThrow(() -> new ResourceNotFoundException("Résident non trouvé"));

        Appartement appartement = appartementRepository.findById(appartementId)
                .orElseThrow(() -> new ResourceNotFoundException("Appartement non trouvé"));

        if (!appartement.peutAccueillirResident()) {
            throw new IllegalArgumentException("Appartement plein (5 personnes max)");
        }

        resident.setAppartement(appartement);
        appartement.getResidents().add(resident);
        appartement.mettreAJourEtat();

        return residentRepository.save(resident);
    }

    @Override
    public Resident obtenirResident(Long id) {
        return residentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Résident non trouvé"));
    }

    @Override
    public List<Resident> obtenirTousLesResidents() {
        return residentRepository.findAll();
    }
}
