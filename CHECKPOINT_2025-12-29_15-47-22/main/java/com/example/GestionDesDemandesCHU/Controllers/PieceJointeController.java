package com.example.GestionDesDemandesCHU.Controllers;

import com.example.GestionDesDemandesCHU.Entities.PieceJointe;
import com.example.GestionDesDemandesCHU.Services.PieceJointeService;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class PieceJointeController {

    private final PieceJointeService pieceJointeService;

    /**
     * Upload des pièces jointes pour une demande
     * POST /api/demandes/{id}/pieces
     */
    @PostMapping(value = "/demandes/{id}/pieces", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadPieces(@PathVariable("id") Integer demandeId,
                                          @RequestPart(value = "files", required = false) List<MultipartFile> files,
                                          @RequestPart(value = "file", required = false) MultipartFile singleFile) {
        try {
            // Normalise: accepter file ou files
            if (singleFile != null) {
                files = files == null ? new java.util.ArrayList<>() : files;
                files.add(singleFile);
            }

            if (files == null || files.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Aucun fichier fourni (clé attendue: file ou files)"));
            }

            List<PieceJointe> saved = pieceJointeService.saveAttachmentsForDemande(demandeId, files);

            if (saved.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Demande non trouvée ou aucun fichier sauvegardé"));
            }

            Map<String, Object> response = new HashMap<>();
            response.put("message", "Pièces jointes sauvegardées avec succès");
            response.put("count", saved.size());
            response.put("ids", saved.stream().map(PieceJointe::getId).toList());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "Erreur lors du téléchargement: " + e.getMessage()));
        }
    }

    /**
     * Récupère toutes les pièces jointes d'une demande
     * GET /api/demandes/{id}/pieces
     */
    @GetMapping("/demandes/{id}/pieces")
    public ResponseEntity<?> getPiecesJointesByDemande(@PathVariable("id") Integer demandeId) {
        try {
            List<PieceJointe> pieces = pieceJointeService.getPiecesJointesByDemandeId(demandeId);
            return ResponseEntity.ok(pieces);
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "Erreur: " + e.getMessage()));
        }
    }

    /**
     * Télécharge une pièce jointe
     * GET /api/pieces/{id}/download
     */
    @GetMapping("/pieces/{id}/download")
    public ResponseEntity<?> downloadPieceJointe(@PathVariable("id") Integer id) {
        try {
            Optional<PieceJointe> piece = pieceJointeService.getPieceJointeById(id);

            if (piece.isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            PieceJointe p = piece.get();
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(p.getContentType()))
                    .header("Content-Disposition", "attachment; filename=\"" + p.getFileName() + "\"")
                    .body(p.getData());
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "Erreur: " + e.getMessage()));
        }
    }

    /**
     * Supprime une pièce jointe
     * DELETE /api/pieces/{id}
     */
    @DeleteMapping("/pieces/{id}")
    public ResponseEntity<?> deletePieceJointe(@PathVariable("id") Integer id) {
        try {
            pieceJointeService.deletePieceJointe(id);
            return ResponseEntity.ok(Map.of("message", "Pièce jointe supprimée avec succès"));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "Erreur: " + e.getMessage()));
        }
    }
}

