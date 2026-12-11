package ch.zhaw.untitled_feature.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
@Service
public class FileService {

    // Alle MP3s landen sicher in deinem Benutzerordner
    private final String UPLOAD_DIR = System.getProperty("user.home") + "/untitled_uploads/";

    public String saveFile(MultipartFile file) {
        if (file == null || file.isEmpty()) return null;

        try {
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            // Wir geben den Pfad zurück, den die WebConfig (und der Browser) erwartet
            return "/uploads/" + fileName;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getUploadDir() {
        return UPLOAD_DIR;
    }
}