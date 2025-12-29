package com.example.GestionDesDemandesCHU.DTO;

import com.example.GestionDesDemandesCHU.Enums.Status;
import lombok.Data;

@Data
public class DemandeAnswerDTO {
    private Integer idDemande;
    private String reponse;
    private Status status;
    private Integer treatedById;

    public Integer getTreatedById() {
        return treatedById;
    }
}
