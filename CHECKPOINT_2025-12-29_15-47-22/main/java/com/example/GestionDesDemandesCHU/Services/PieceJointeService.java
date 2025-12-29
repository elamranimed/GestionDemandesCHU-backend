package com.example.GestionDesDemandesCHU.Services;

import com.example.GestionDesDemandesCHU.Entities.Demande;
import com.example.GestionDesDemandesCHU.Entities.PieceJointe;
import com.example.GestionDesDemandesCHU.Resposotories.DemandeRepo;
import com.example.GestionDesDemandesCHU.Resposotories.PieceJointeRepo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@AllArgsConstructor
@Slf4j
public class PieceJointeService {

    private final PieceJointeRepo pieceJointeRepo;
    private final DemandeRepo demandeRepo;

    /**
     * Sauvegarde les fichiers joints pour une demande existante
     */
    public List<PieceJointe> saveAttachmentsForDemande(Integer demandeId, List<MultipartFile> files) throws IOException {
        Optional<Demande> opt = demandeRepo.findById(demandeId);
        if (opt.isEmpty()) {
            log.warn("Demande avec l'ID {} non trouvée", demandeId);
            return List.of();
        }

        Demande demande = opt.get();
        List<PieceJointe> saved = new ArrayList<>();

        for (MultipartFile f : files) {
            if (f == null || f.isEmpty()) continue;

            PieceJointe pieceJointe = new PieceJointe();
            pieceJointe.setFileName(f.getOriginalFilename());
            pieceJointe.setContentType(f.getContentType());
            pieceJointe.setData(f.getBytes());
            pieceJointe.setDemande(demande);

            saved.add(pieceJointeRepo.save(pieceJointe));
            log.info("Pièce jointe '{}' sauvegardée pour la demande ID: {}", f.getOriginalFilename(), demandeId);
        }
        return saved;
    }

    /**
     * Récupère toutes les pièces jointes d'une demande
     */
    public List<PieceJointe> getPiecesJointesByDemandeId(Integer demandeId) {
        return pieceJointeRepo.findByDemandeIdDemande(demandeId);
    }

    /**
     * Récupère une pièce jointe par son ID
     */
    public Optional<PieceJointe> getPieceJointeById(Integer id) {
        return pieceJointeRepo.findById(id);
    }

    /**
     * Supprime une pièce jointe
     */
    public void deletePieceJointe(Integer id) {
        if (pieceJointeRepo.existsById(id)) {
            pieceJointeRepo.deleteById(id);
            log.info("Pièce jointe ID: {} supprimée", id);
        }
    }
}

