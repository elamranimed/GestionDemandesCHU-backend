package com.example.GestionDesDemandesCHU.Resposotories;

import com.example.GestionDesDemandesCHU.Entities.PieceJointe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PieceJointeRepo extends JpaRepository<PieceJointe, Integer> {
    List<PieceJointe> findByDemandeIdDemande(Integer demandeId);
}

