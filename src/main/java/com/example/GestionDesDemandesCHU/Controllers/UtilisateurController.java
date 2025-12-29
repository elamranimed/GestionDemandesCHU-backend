package com.example.GestionDesDemandesCHU.Controllers;

import com.example.GestionDesDemandesCHU.DTO.AdminCreateUserRequest;
import com.example.GestionDesDemandesCHU.Entities.Utilisateur;
import com.example.GestionDesDemandesCHU.Services.UtilisateurService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
@RequestMapping("/admin/users")
public class UtilisateurController {
    private final UtilisateurService utilService;

    @GetMapping
    public ResponseEntity<List<Utilisateur>> listUsers(){
        return ResponseEntity.ok(utilService.getAll());
    }

    @GetMapping("/by-login/{login}")
    public ResponseEntity<Utilisateur> getByLogin(@PathVariable String login){
        Utilisateur u = utilService.findByLogin(login);
        if (u == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(u);
    }

    // Création d'un utilisateur RESPONSABLE via identifiant/motDePasse
    @PostMapping
    public ResponseEntity<Utilisateur> createResponsable(@RequestBody AdminCreateUserRequest body){
        Utilisateur u = new Utilisateur();
        u.setLogin(body.getIdentifiant());
        u.setPassword(body.getMotDePasse());
        // On ne mélange pas avec Demande: pas de cin/nom/prenom ici si non requis
        Utilisateur created = utilService.createResponsable(u);
        return ResponseEntity.ok(created);
    }

    // Mise à jour login/motDePasse
    @PutMapping("/{id}")
    public ResponseEntity<Utilisateur> updateResponsable(@PathVariable Integer id, @RequestBody AdminCreateUserRequest body){
        Optional<Utilisateur> updated = utilService.updateCredentials(id, body.getIdentifiant(), body.getMotDePasse());
        return updated.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Suppression d'un utilisateur par id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id){
        utilService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
