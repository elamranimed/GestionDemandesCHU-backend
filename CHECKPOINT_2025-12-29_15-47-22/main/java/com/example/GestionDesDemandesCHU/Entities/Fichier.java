package com.example.GestionDesDemandesCHU.Entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="Fichier")
@Entity
public class Fichier  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idFichier;
    private String nomFichier;
    private String typeFichier;
    private double tailleFichier;
    @Lob
    @Column(columnDefinition = "VARBINARY(MAX)")
    private byte[] data;

    /*
    @OneToOne
    @JoinColumn(name = "demande_id", nullable = false)
    private Demande demande;*/

}
