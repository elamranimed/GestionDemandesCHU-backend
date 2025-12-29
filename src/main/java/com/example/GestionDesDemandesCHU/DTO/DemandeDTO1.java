package com.example.GestionDesDemandesCHU.DTO;

import com.example.GestionDesDemandesCHU.Enums.Status;
import com.example.GestionDesDemandesCHU.Enums.Type;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Date;

@Data
public class DemandeDTO1 {
    private Integer idDemande;
    private String cin;
    private String nom;
    private String prenom;
    private String cat_professionel;
    private String email;
    private Date created_at;
    private Type type;
    private String application;
    private Status status;
}
