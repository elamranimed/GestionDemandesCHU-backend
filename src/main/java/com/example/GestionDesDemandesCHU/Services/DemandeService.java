package com.example.GestionDesDemandesCHU.Services;

import com.example.GestionDesDemandesCHU.DTO.DemandeAnswerDTO;
import com.example.GestionDesDemandesCHU.DTO.DemandeCreationDTO;
import com.example.GestionDesDemandesCHU.DTO.DemandeDTO1;
import com.example.GestionDesDemandesCHU.DTO.DemandeModificationDTO;
import com.example.GestionDesDemandesCHU.Entities.Demande;
import com.example.GestionDesDemandesCHU.Mapper.Transformer;
import com.example.GestionDesDemandesCHU.Resposotories.DemandeRepo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
@Transactional
@Slf4j
public class DemandeService {
    private final DemandeRepo demandeRepo;
    private final Transformer mapper;

    public Demande createDemande(DemandeCreationDTO dto){
        return demandeRepo.save(mapper.fromDemandeCreationDTOtoDemande(dto));
    }

    public Demande updateDemande(DemandeModificationDTO dto){
        Demande demande =  demandeRepo.findById(dto.getIdDemande()).orElse(null);
        return demandeRepo.save(mapper.fromDemandeModificationDTOtoDemande(dto,demande));
    }

    public Demande answerDemande(DemandeAnswerDTO dto){
        Demande demande=demandeRepo.findById(dto.getIdDemande()).orElse(null);
        return demandeRepo.save(mapper.fromDemandeAnswerDTOtoDemande(dto,demande));
    }

    public void deleteDemande(Integer idDemande){
        demandeRepo.deleteDemandeByIdDemande(idDemande);
    }


    public Optional<Demande> consulterDemande(Integer idDemande){
        return demandeRepo.findById(idDemande);
    }

    public List<DemandeDTO1> getDemandesDTO1(){
        List<Demande> demandes = demandeRepo.findAll();
        return demandes.stream()
                .map(customer -> mapper.toDemandeDTO1(customer))
                .collect(Collectors.toList());

    }


}
