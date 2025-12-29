package com.example.GestionDesDemandesCHU.Mapper;

import com.example.GestionDesDemandesCHU.DTO.DemandeAnswerDTO;
import com.example.GestionDesDemandesCHU.DTO.DemandeCreationDTO;
import com.example.GestionDesDemandesCHU.DTO.DemandeDTO1;
import com.example.GestionDesDemandesCHU.DTO.DemandeModificationDTO;
import com.example.GestionDesDemandesCHU.Entities.Demande;
import com.example.GestionDesDemandesCHU.Entities.Utilisateur;
import com.example.GestionDesDemandesCHU.Resposotories.UtilisateurRepo;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class Transformer {

    private static final Logger log = LoggerFactory.getLogger(Transformer.class);
    private final UtilisateurRepo userRepo;

    public DemandeCreationDTO toDemandeCreationDTO(Demande demande) {
        if (demande == null)
            return null;
        DemandeCreationDTO dto = new DemandeCreationDTO();
        BeanUtils.copyProperties(demande, dto);
        return dto;
    }

    public Demande fromDemandeCreationDTOtoDemande(DemandeCreationDTO dto){
        if(dto == null)
            return null;
        Demande demande = new Demande();
        Utilisateur creator = userRepo.findById(dto.getCreatedById()).orElse(null);
        if (creator == null) {
            log.warn("Creator with ID {} not found", dto.getCreatedById());
            throw new RuntimeException("Creator not found with ID: " + dto.getCreatedById());
        }
        demande.setCreatedBy(creator);
        BeanUtils.copyProperties(dto, demande);
        return demande;
    }

    public DemandeAnswerDTO toDemandeAnswerDTO(Demande demande) {
        if (demande == null)
            return null;
        DemandeAnswerDTO dto = new DemandeAnswerDTO();
        BeanUtils.copyProperties(demande, dto);
        return dto;
    }

    public Demande fromDemandeAnswerDTOtoDemande(DemandeAnswerDTO dto, Demande demande){
        if(dto == null)
            return null;
        Utilisateur admin = userRepo.findById(dto.getTreatedById()).orElse(null);
        if (admin == null) {
            log.warn("Admin with ID {} not found", dto.getTreatedById());
            throw new RuntimeException("Admin not found with ID: " + dto.getTreatedById());
        }
        demande.setTreatedBy(admin);
        BeanUtils.copyProperties(dto, demande);
        return demande;
    }

    public DemandeModificationDTO toDemandeModificationDTO(Demande demande){
        if (demande == null)
            return null;
        DemandeModificationDTO dto = new DemandeModificationDTO();
        BeanUtils.copyProperties(demande, dto);
        return dto;
    }

    public Demande fromDemandeModificationDTOtoDemande(DemandeModificationDTO dto, Demande demande){
        if(dto == null)
            return null;
        BeanUtils.copyProperties(dto, demande);
        return demande;
    }

    public DemandeDTO1 toDemandeDTO1(Demande demande){
        if (demande == null)
            return null;

        DemandeDTO1 dto = new DemandeDTO1();
        BeanUtils.copyProperties(demande, dto);
        return dto;
    }

    // Ajout d'un constructeur explicite pour garantir l'injection correcte
    public Transformer(UtilisateurRepo userRepo) {
        this.userRepo = userRepo;
    }
}
