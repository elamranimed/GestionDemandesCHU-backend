package com.example.GestionDesDemandesCHU.Controllers;

import com.example.GestionDesDemandesCHU.Entities.Fichier;
import com.example.GestionDesDemandesCHU.Services.FichierService;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.Data;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Data
@RestController
public class FichierController {

    private final FichierService fichSrcv;

    @PostMapping(value="/upload_file", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadExcel(
            @Parameter(description = "Excel/CSV file to upload")
            @RequestParam("file") MultipartFile file) {
        try {
            // Extraire le username depuis le JWT
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || authentication.getPrincipal() == null) {
                return ResponseEntity.status(401)
                        .body(Map.of("error", "Non authentifié"));
            }
            String username = authentication.getName();

            // Appeler le service avec le username
            Map<String, Object> summary = fichSrcv.uploadFile(file, username);

            return ResponseEntity.ok(summary);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("error", "Erreur lors de l'upload: " + e.getMessage()));
        }
    }

    @GetMapping("/download_file/{id}")
    public ResponseEntity<byte[]> downloadExcel(
            @Parameter(description = "ID of the Excel file")
            @PathVariable Integer id) {
        Fichier fichier = fichSrcv.getFile(id);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(fichier.getTypeFichier()))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fichier.getNomFichier() + "\"")
                .body(fichier.getData());
    }

}
