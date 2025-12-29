package com.example.GestionDesDemandesCHU.Resposotories;

import com.example.GestionDesDemandesCHU.Entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UtilisateurRepo extends JpaRepository<Utilisateur,Integer> {
    Optional<Utilisateur> findByLogin(String login);
}
