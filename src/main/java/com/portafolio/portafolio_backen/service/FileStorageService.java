package com.portafolio.portafolio_backen.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageService {

    @Value("${file.upload.dir}")
    private String uploadDir;

    public String storeFile(MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new IOException("El archivo está vacio");
        }

        String originalFilename = file.getOriginalFilename();
        String extension = "";

        if (originalFilename != null) {
            int doIndex = originalFilename.lastIndexOf('.');
            if (doIndex > 0) {
                extension = originalFilename.substring(doIndex);
            }
        }

        //Nombre del archivo y la extencion
        String fileName = UUID.randomUUID().toString() + extension;

        //Creacion de la ruta
        Path filePath = Paths.get(uploadDir , fileName).normalize();
        //Copia del archivo al destinp
        Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
        //retorno de la url
        return "/img/projects/" + fileName;
    }

}
