package com.example.GestionDesDemandesCHU.Entities;

import com.example.GestionDesDemandesCHU.Enums.Role;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Utilisateurs",
        uniqueConstraints = {
                @UniqueConstraint(name = "UK_User_Email", columnNames = {"email"})
        })
@Entity
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user",nullable = false)
    private Integer idUser;
    @Column(nullable = true)
    private String nom;
    @Column(nullable = true)
    private String prenom;
    private String cat_professionel;
    @Column(nullable = true)
    private String email; // facultatif
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role; //enum
    @Column(nullable = false, unique = true)
    private String login;
    @Column(nullable = false)
    private String password;

    @OneToMany(mappedBy = "created_by",cascade = CascadeType.ALL)
    @JsonManagedReference("respo-demande")
    private List<Demande> listeDemandeCrees;


    @OneToMany(mappedBy = "treated_by",cascade = CascadeType.ALL)
    @JsonManagedReference("admin-demande")
    private List<Demande> listeDemandesTraitesParIt;

    // Many users belong to one service
    @ManyToOne(cascade = CascadeType.ALL)
    @JsonBackReference("service_user")
    @JoinColumn(name = "idService")
    private Service service;
}
