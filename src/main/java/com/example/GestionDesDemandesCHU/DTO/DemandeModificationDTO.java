package com.example.GestionDesDemandesCHU.DTO;

import com.example.GestionDesDemandesCHU.Enums.Type;
import lombok.Data;

@Data
public class DemandeModificationDTO {
    private Integer idDemande;
    private String cin;
    private String nom;
    private String prenom;
    private String cat_professionel;
    private String email;
    private Type type;
    private String application;
    private String motif;
}
