package com.example.GestionDesDemandesCHU.Entities;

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
@Table(name="Services")
@Entity
public class Service {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idService;
    @Column(nullable = false,name = "nom_service")
    private String nomService;

    @ManyToOne(cascade = CascadeType.ALL)
    @JsonBackReference("service_dpt")
    @JoinColumn(name = "idDepartement")
    private Departement departement;

    @OneToMany(mappedBy = "service", cascade = CascadeType.ALL)
    @JsonManagedReference("service_user")
    private List<Utilisateur> users;
}
