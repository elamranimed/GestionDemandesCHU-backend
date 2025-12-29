package com.example.GestionDesDemandesCHU.Entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Table(name="Departements")
@Entity
public class Departement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Integer idDepartement;
    private String nom_Departement;

    // One Department has many Services
    @JsonManagedReference("service_dpt")
    @OneToMany(mappedBy = "departement", cascade = CascadeType.ALL)
    private List<Service> services;
}
