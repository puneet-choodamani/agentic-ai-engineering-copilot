package com.puneet.copilot.service;


import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@Service
public class FileStorageService {

    private static final String UPLOAD_DIR = "uploads";

    public void extractZip( MultipartFile zipFile, String repositoryId ) throws IOException {

        Path repositoryPath = Paths.get(UPLOAD_DIR, repositoryId);

        Files.createDirectories(repositoryPath);


        try (ZipInputStream zis = new ZipInputStream(zipFile.getInputStream())) {

            ZipEntry zipEntry;
            while ((zipEntry = zis.getNextEntry()) != null) {

                Path filePath = repositoryPath.resolve(zipEntry.getName());

                if (zipEntry.isDirectory()) {
                    Files.createDirectories(filePath);
                } else {
                    Files.createDirectories(
                            filePath.getParent());

                    Files.copy(
                            zis,
                            filePath,
                            StandardCopyOption.REPLACE_EXISTING);
                }

            }
        }


    }


}
