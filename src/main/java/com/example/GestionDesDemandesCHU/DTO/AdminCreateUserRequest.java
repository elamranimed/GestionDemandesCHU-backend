package com.example.GestionDesDemandesCHU.DTO;

import lombok.Data;

@Data
public class AdminCreateUserRequest {
    private String identifiant; // login
    private String motDePasse;  // password
}

