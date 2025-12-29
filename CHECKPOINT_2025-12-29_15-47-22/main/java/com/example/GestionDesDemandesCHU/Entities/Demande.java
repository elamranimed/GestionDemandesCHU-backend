package com.example.GestionDesDemandesCHU.Entities;

import com.example.GestionDesDemandesCHU.Enums.Status;
import com.example.GestionDesDemandesCHU.Enums.Type;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="Demandes",
        uniqueConstraints =  @UniqueConstraint(name = "UK_Demande_Cin", columnNames = {"cin","idDemande"}))
@Entity
public class Demande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Integer idDemande;
    private String cin;
    private String nom;
    private String prenom;
    private String cat_professionel;
    private String email;
    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private Date created_at;
    @UpdateTimestamp
    private Date updated_at;
    @Enumerated(EnumType.STRING)
    private Type type;
    private String application;
    private String motif;
    private String reponse;
    @Enumerated(EnumType.STRING)
    private Status status; //enumeration

    @ManyToOne(optional = false)
    @JoinColumn(name = "created_by") //created_by_id  FK
    @JsonBackReference("respo-demande")
    private Utilisateur created_by;

    @ManyToOne(optional = true)
    @JsonBackReference("admin-demande")
    @JoinColumn(name = "treated_by", updatable = false ) //traitee_par_id FK
    private Utilisateur treated_by;

    @OneToMany(mappedBy = "demande", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JsonManagedReference("demande-pieces")
    private List<PieceJointe> piecesJointes;

    @com.fasterxml.jackson.annotation.JsonProperty("id")
    public Integer getJsonId() {
        return idDemande;
    }

    public void setCreatedBy(Utilisateur createdBy) {
        this.created_by = createdBy;
    }

    public void setTreatedBy(Utilisateur treatedBy) {
        this.treated_by = treatedBy;
    }
}