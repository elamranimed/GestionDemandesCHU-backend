package com.example.GestionDesDemandesCHU.Controllers;

import com.example.GestionDesDemandesCHU.DTO.LoginRequest;
import com.example.GestionDesDemandesCHU.DTO.LoginResponse;
import com.example.GestionDesDemandesCHU.Entities.Utilisateur;
import com.example.GestionDesDemandesCHU.Services.UtilisateurService;
import com.example.GestionDesDemandesCHU.Security.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {
    
    private final UtilisateurService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            // Rechercher l'utilisateur par login
            Utilisateur user = userService.findByLogin(request.getLogin());
            
            if (user == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse("Identifiants incorrects"));
            }
            
            // Vérifier le mot de passe
            if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ErrorResponse("Identifiants incorrects"));
            }
            
            // Générer le token JWT
            String token = jwtUtil.generateToken(user);
            
            // Retourner la réponse avec le token et l'utilisateur
            LoginResponse response = new LoginResponse(token, user);
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorResponse("Erreur lors de la connexion"));
        }
    }
    
    // Classe interne pour les erreurs
    public static class ErrorResponse {
        private String message;
        
        public ErrorResponse(String message) {
            this.message = message;
        }
        
        public String getMessage() {
            return message;
        }
        
        public void setMessage(String message) {
            this.message = message;
        }
    }
}
