package com.example.BeatCartel;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class Servicee {

    @Autowired
    UserRepo repo;

    public void store(int uid,
                    String aname,
                    String bname,
                    String genre,
                    MultipartFile file) throws Exception {

        // Create uploads folder if it doesn't exist
        Path uploadPath = Paths.get("uploads");

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Save the uploaded file
        String fileName = file.getOriginalFilename();
        Path filePath = uploadPath.resolve(fileName);

        Files.copy(file.getInputStream(), filePath);

        // Save data in the database
        User user = new User();

        user.setUid(uid);
        user.setAname(aname);
        user.setBname(bname);
        user.setGenre(genre);
        user.setAudioPath(filePath.toString());

        repo.save(user);
    }

    public List<User> getall(){

        return repo.findAll();

    }
}