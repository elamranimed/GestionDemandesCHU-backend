package com.example.GestionDesDemandesCHU.Controllers;

import com.example.GestionDesDemandesCHU.Entities.Fichier;
import com.example.GestionDesDemandesCHU.Resposotories.FichierRepo;
import com.example.GestionDesDemandesCHU.Services.FichierService;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.Data;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Data
@RestController
public class FichierController {

    private final FichierService fichSrcv;

    @PostMapping(value="/upload_file",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadExcel(
            @Parameter(description = "Excel file to upload")
            @RequestParam("file") MultipartFile file) throws IOException {

        fichSrcv.uploadFile(file);
        return ResponseEntity.ok("Excel file uploaded and saved successfully!");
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
