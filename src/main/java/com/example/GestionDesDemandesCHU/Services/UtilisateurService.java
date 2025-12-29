package com.example.GestionDesDemandesCHU.Services;

import com.example.GestionDesDemandesCHU.Entities.Utilisateur;
import com.example.GestionDesDemandesCHU.Enums.Role;
import com.example.GestionDesDemandesCHU.Resposotories.UtilisateurRepo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@AllArgsConstructor
@Service
@Transactional
@Slf4j
public class UtilisateurService {

    private final UtilisateurRepo utilRepo;
    private final PasswordEncoder passwordEncoder;

    public Utilisateur addUser(Utilisateur utilisateur){
        return utilRepo.save(utilisateur);
    }

    public Utilisateur findByLogin(String login) {
        return utilRepo.findByLogin(login)
                .orElse(null);
    }

    // Crée un utilisateur avec rôle RESPONSABLE, encode le mot de passe (login et mot de passe uniquement)
    public Utilisateur createResponsable(Utilisateur utilisateur) {
        if (utilisateur == null) return null;
        utilisateur.setRole(Role.RESPONSABLE);
        if (utilisateur.getPassword() != null) {
            utilisateur.setPassword(passwordEncoder.encode(utilisateur.getPassword()));
        }
        // Aucun fallback login=email: on respecte strictement les champs fournis
        return utilRepo.save(utilisateur);
    }

    public void deleteById(Integer id) {
        if (id == null) return;
        if (utilRepo.existsById(id)) {
            utilRepo.deleteById(id);
        }
    }

    public Optional<Utilisateur> updateCredentials(Integer id, String newLogin, String newPassword) {
        if (id == null) return Optional.empty();
        return utilRepo.findById(id).map(u -> {
            if (newLogin != null && !newLogin.isBlank()) {
                u.setLogin(newLogin);
            }
            if (newPassword != null && !newPassword.isBlank()) {
                u.setPassword(passwordEncoder.encode(newPassword));
            }
            return utilRepo.save(u);
        });
    }

    public java.util.List<Utilisateur> getAll() {
        return utilRepo.findAll();
    }
}
