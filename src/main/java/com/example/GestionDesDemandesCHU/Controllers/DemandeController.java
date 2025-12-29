package com.example.GestionDesDemandesCHU.Controllers;

import com.example.GestionDesDemandesCHU.DTO.DemandeAnswerDTO;
import com.example.GestionDesDemandesCHU.DTO.DemandeCreationDTO;
import com.example.GestionDesDemandesCHU.DTO.DemandeDTO1;
import com.example.GestionDesDemandesCHU.DTO.DemandeModificationDTO;
import com.example.GestionDesDemandesCHU.Entities.Demande;
import com.example.GestionDesDemandesCHU.Mapper.Transformer;
import com.example.GestionDesDemandesCHU.Services.DemandeService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/api")
@Transactional
public class DemandeController {
    private final DemandeService demService;
    private final Transformer mapper;

    @PostMapping("/sendDemande")
    public ResponseEntity<Map<String, Object>> sendDemande(@RequestBody DemandeCreationDTO demandedto){
        Demande createdDemande = demService.createDemande(demandedto);
        return ResponseEntity.status(201)
                .body(Map.of(
                        "id", createdDemande.getIdDemande(),
                        "demande", createdDemande
                ));
    }
    @PutMapping("/answerDemande/{id}")
    public ResponseEntity<DemandeAnswerDTO> answerDemande(@RequestBody DemandeAnswerDTO demandedto,
                                                          @PathVariable   Integer id){
        return ResponseEntity.ok(mapper.toDemandeAnswerDTO(demService.answerDemande(demandedto)));
    }
    @PutMapping("/updateDemande/{id}")
    public ResponseEntity<DemandeModificationDTO> updateDemande(@RequestBody @Valid DemandeModificationDTO demandedto
    ,@PathVariable Integer id){
        return ResponseEntity.ok(mapper.toDemandeModificationDTO(demService.updateDemande(demandedto)));
    }

    @DeleteMapping("/anullerDemande/{id}")
    public ResponseEntity<?> annulerDemande(@PathVariable("id") Integer idDemande){
        demService.deleteDemande(idDemande);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/demande/{id}")
    public ResponseEntity<Optional<Demande>> consulterDemande(@PathVariable("id") Integer idDemande){
        return ResponseEntity.ok(demService.consulterDemande(idDemande));
    }

    @GetMapping("/demandes")
    public ResponseEntity<List<DemandeDTO1>> consulterDemandes(){
        return ResponseEntity.ok(demService.getDemandesDTO1());
    }





}
