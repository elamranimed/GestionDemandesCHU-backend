package com.example.GestionDesDemandesCHU.Resposotories;

import com.example.GestionDesDemandesCHU.Entities.Fichier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FichierRepo extends JpaRepository<Fichier,Integer> {
}
