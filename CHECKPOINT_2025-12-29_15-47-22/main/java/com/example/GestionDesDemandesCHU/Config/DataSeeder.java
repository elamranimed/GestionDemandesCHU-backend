package com.example.GestionDesDemandesCHU.Config;

import com.example.GestionDesDemandesCHU.Entities.Utilisateur;
import com.example.GestionDesDemandesCHU.Enums.Role;
import com.example.GestionDesDemandesCHU.Resposotories.UtilisateurRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UtilisateurRepo utilisateurRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        seedOrUpdateUser("admin", "Admin", "Principal", "admin@chu.local", Role.ADMIN, "changeme123");
        seedOrUpdateUser("responsable", "Responsable", "Service", "responsable@chu.local", Role.RESPONSABLE, "changeme123");
    }

    private void seedOrUpdateUser(String login, String nom, String prenom, String email, Role role, String rawPassword) {
        utilisateurRepo.findByLogin(login).ifPresentOrElse(user -> {
            // Update role and password to ensure credentials stay valid
            boolean changed = false;
            if (user.getRole() != role) {
                user.setRole(role);
                changed = true;
            }
            // Always reset the password to the expected default to avoid drift
            String encoded = passwordEncoder.encode(rawPassword);
            if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
                user.setPassword(encoded);
                changed = true;
            }
            if (user.getNom() == null) { user.setNom(nom); changed = true; }
            if (user.getPrenom() == null) { user.setPrenom(prenom); changed = true; }
            if (user.getEmail() == null) { user.setEmail(email); changed = true; }
            if (changed) {
                utilisateurRepo.save(user);
            }
        }, () -> {
            Utilisateur user = new Utilisateur();
            user.setNom(nom);
            user.setPrenom(prenom);
            user.setEmail(email);
            user.setRole(role);
            user.setLogin(login);
            user.setPassword(passwordEncoder.encode(rawPassword));
            utilisateurRepo.save(user);
        });
    }
}
