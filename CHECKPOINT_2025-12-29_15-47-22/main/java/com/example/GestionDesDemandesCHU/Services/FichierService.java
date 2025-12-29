package com.example.GestionDesDemandesCHU.Services;

import com.example.GestionDesDemandesCHU.Entities.Demande;
import com.example.GestionDesDemandesCHU.Entities.Fichier;
import com.example.GestionDesDemandesCHU.Resposotories.DemandeRepo;
import com.example.GestionDesDemandesCHU.Resposotories.FichierRepo;
import lombok.Data;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Data
@Service
public class FichierService {

    private final FichierRepo FileRepository;
    private final DemandeRepo demandeRepo;

    public Fichier uploadFile(MultipartFile file) throws IOException {
        //Demande demande = demandeRepo.findById(idDemande).orElse(null);
        Fichier fichier = new Fichier();
        fichier.setNomFichier(file.getOriginalFilename());
        fichier.setTypeFichier(file.getContentType());
        fichier.setData(file.getBytes());
        fichier.setTailleFichier((double) file.getSize() / (1024 * 1024));
        //fichier.setDemande(demande);
        return FileRepository.save(fichier);
    }

    public Fichier getFile(Integer id) {
        return FileRepository.findById(id).orElse(null);
    }

}
