package com.example.GestionDesDemandesCHU.Resposotories;

import com.example.GestionDesDemandesCHU.Entities.Service;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepo extends JpaRepository<Service,Integer> {
}
