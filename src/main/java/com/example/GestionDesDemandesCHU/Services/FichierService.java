package com.example.GestionDesDemandesCHU.Services;

import com.example.GestionDesDemandesCHU.Entities.Demande;
import com.example.GestionDesDemandesCHU.Entities.Fichier;
import com.example.GestionDesDemandesCHU.Entities.Utilisateur;
import com.example.GestionDesDemandesCHU.Enums.Status;
import com.example.GestionDesDemandesCHU.Enums.Type;
import com.example.GestionDesDemandesCHU.Resposotories.DemandeRepo;
import com.example.GestionDesDemandesCHU.Resposotories.FichierRepo;
import com.example.GestionDesDemandesCHU.Resposotories.UtilisateurRepo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Data
@Service
@AllArgsConstructor
@Slf4j
public class FichierService {

    private final com.example.GestionDesDemandesCHU.Resposotories.FichierRepo FileRepository;
    private final DemandeRepo demandeRepo;
    private final UtilisateurRepo utilisateurRepo;

    public Map<String, Object> uploadFile(MultipartFile file, String username) throws IOException {
        Utilisateur user = utilisateurRepo.findByLogin(username)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur non trouvé: " + username));

        String lowerName = Optional.ofNullable(file.getOriginalFilename()).orElse("").toLowerCase(Locale.ROOT);
        boolean isExcel = lowerName.endsWith(".xlsx") || lowerName.endsWith(".xls")
                || Optional.ofNullable(file.getContentType()).orElse("").contains("excel")
                || Optional.ofNullable(file.getContentType()).orElse("").contains("spreadsheet");
        boolean isCsv = lowerName.endsWith(".csv") || Optional.ofNullable(file.getContentType()).orElse("").contains("csv");
        if (!isExcel && !isCsv) {
            throw new IllegalArgumentException("Format de fichier non supporté (xlsx/xls/csv)");
        }

        List<Map<String, Object>> errors = new ArrayList<>();
        int created = 0;

        if (isExcel) {
            try (Workbook workbook = WorkbookFactory.create(file.getInputStream())) {
                Sheet sheet = workbook.getSheetAt(0);
                int rowIndex = 0;
                for (Row row : sheet) {
                    if (rowIndex++ == 0) continue; // skip header
                    if (isRowEmpty(row)) continue;
                    String cin = getCellString(row, 0);
                    String nom = getCellString(row, 1);
                    String prenom = getCellString(row, 2);
                    String email = getCellString(row, 3);
                    String catProf = getCellString(row, 4);
                    String typeStr = getCellString(row, 5);
                    String application = getCellString(row, 6);
                    String motif = getCellString(row, 7);

                    String error = validateRow(cin, nom, prenom, email, catProf, typeStr, application, motif);
                    if (error != null) {
                        errors.add(Map.of("row", rowIndex, "message", error));
                        continue;
                    }
                    try {
                        Demande demande = buildDemande(cin, nom, prenom, email, catProf, typeStr, application, motif, user);
                        demandeRepo.save(demande);
                        created++;
                    } catch (Exception e) {
                        errors.add(Map.of("row", rowIndex, "message", e.getMessage()));
                    }
                }
            }
        } else {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
                String line;
                int rowIndex = 0;
                while ((line = br.readLine()) != null) {
                    if (rowIndex++ == 0) continue; // header
                    String[] parts = line.split(",", -1);
                    if (parts.length < 8) {
                        errors.add(Map.of("row", rowIndex, "message", "Ligne incomplète"));
                        continue;
                    }
                    String cin = parts[0].trim();
                    String nom = parts[1].trim();
                    String prenom = parts[2].trim();
                    String email = parts[3].trim();
                    String catProf = parts[4].trim();
                    String typeStr = parts[5].trim();
                    String application = parts[6].trim();
                    String motif = parts[7].trim();

                    String error = validateRow(cin, nom, prenom, email, catProf, typeStr, application, motif);
                    if (error != null) {
                        errors.add(Map.of("row", rowIndex, "message", error));
                        continue;
                    }
                    try {
                        Demande demande = buildDemande(cin, nom, prenom, email, catProf, typeStr, application, motif, user);
                        demandeRepo.save(demande);
                        created++;
                    } catch (Exception e) {
                        errors.add(Map.of("row", rowIndex, "message", e.getMessage()));
                    }
                }
            }
        }

        Map<String, Object> summary = new HashMap<>();
        summary.put("created", created);
        summary.put("errors", errors);
        return summary;
    }

    private boolean isRowEmpty(Row row) {
        for (int cn = 0; cn < 8; cn++) {
            Cell cell = row.getCell(cn);
            if (cell != null && cell.getCellType() != CellType.BLANK && !getCellString(row, cn).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    private String getCellString(Row row, int index) {
        Cell cell = row.getCell(index, Row.MissingCellPolicy.CREATE_NULL_AS_BLANK);
        cell.setCellType(CellType.STRING);
        return cell.getStringCellValue().trim();
    }

    private String validateRow(String cin, String nom, String prenom, String email,
                               String catProf, String typeStr, String application, String motif) {
        if (cin.isEmpty() || nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || catProf.isEmpty() || typeStr.isEmpty() || application.isEmpty() || motif.isEmpty()) {
            return "Champs obligatoires manquants";
        }
        Set<String> cats = Set.of("MEDECIN_RESIDENT", "SECRETAIRE", "TECHNICIEN");
        if (!cats.contains(catProf.toUpperCase(Locale.ROOT))) return "Catégorie invalide";
        try { Type.valueOf(typeStr.toUpperCase(Locale.ROOT)); } catch (Exception e) { return "Type invalide"; }
        Set<String> apps = Set.of("SIH", "PORTAIL_RH", "VPN");
        if (!apps.contains(application.toUpperCase(Locale.ROOT))) return "Application invalide";
        return null;
    }

    private Demande buildDemande(String cin, String nom, String prenom, String email,
                                 String catProf, String typeStr, String application, String motif,
                                 Utilisateur user) {
        Demande d = new Demande();
        d.setCin(cin);
        d.setNom(nom);
        d.setPrenom(prenom);
        d.setEmail(email);
        d.setCat_professionel(catProf.toUpperCase(Locale.ROOT));
        d.setType(Type.valueOf(typeStr.toUpperCase(Locale.ROOT)));
        d.setApplication(application.toUpperCase(Locale.ROOT));
        d.setMotif(motif);
        d.setStatus(Status.RECU);
        d.setCreatedBy(user);
        return d;
    }

    public com.example.GestionDesDemandesCHU.Entities.Fichier getFile(Integer id) {
        return FileRepository.findById(id).orElse(null);
    }
}
