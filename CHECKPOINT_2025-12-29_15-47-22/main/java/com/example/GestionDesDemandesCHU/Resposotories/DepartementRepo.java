package com.example.GestionDesDemandesCHU.Resposotories;

import com.example.GestionDesDemandesCHU.Entities.Departement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartementRepo extends JpaRepository<Departement,Integer> {
}
