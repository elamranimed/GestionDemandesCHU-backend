package com.example.GestionDesDemandesCHU.DTO;

import com.example.GestionDesDemandesCHU.Enums.Status;
import com.example.GestionDesDemandesCHU.Enums.Type;
import lombok.Data;

@Data
public class DemandeCreationDTO {
    private String cin;
    private String nom;
    private String prenom;
    private String cat_professionel;
    private String email;
    private Type type;
    private String application;
    private String motif;
    private Status status;
    private Integer createdById;

    public Integer getCreatedById() {
        return createdById;
    }
}
