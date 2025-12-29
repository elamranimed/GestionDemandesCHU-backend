package com.example.GestionDesDemandesCHU.Resposotories;

import com.example.GestionDesDemandesCHU.Entities.Demande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DemandeRepo extends JpaRepository<Demande,Integer> {
    void deleteDemandeByIdDemande(Integer id);
}
