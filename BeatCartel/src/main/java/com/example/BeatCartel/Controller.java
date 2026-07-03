package com.example.BeatCartel;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@CrossOrigin("*")
public class Controller {

    @Autowired
    Servicee s;

    @PostMapping("/upload")
    public String upload(

            @RequestParam int uid,
            @RequestParam String aname,
            @RequestParam String bname,
            @RequestParam String genre,
            @RequestParam MultipartFile file) throws Exception {

        s.store(uid, aname, bname, genre, file);

        return "Upload Successful";
    }

    @GetMapping("/songs")
    public List<User> function(){
        return s.getall();
        
    }


}