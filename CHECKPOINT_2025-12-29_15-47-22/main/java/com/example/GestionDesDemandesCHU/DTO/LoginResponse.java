package com.example.GestionDesDemandesCHU.DTO;

import com.example.GestionDesDemandesCHU.Entities.Utilisateur;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {
    private String token;
    private Utilisateur user;
}
