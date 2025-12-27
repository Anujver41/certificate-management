package com.example.certificate.controller;

import com.example.certificate.entity.Certificate;
import com.example.certificate.repository.CertificateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Controller
public class CertificateController {

    @Autowired
    private CertificateRepository repository;

    // SHOW PAGE
    @GetMapping("/")
    public String viewCertificates(Model model) {
        List<Certificate> certificates = repository.findAll();
        model.addAttribute("certificates", certificates);
        return "certificates";
    }

    // UPLOAD IMAGE
    @PostMapping("/upload")
    public String uploadCertificate(@RequestParam("image") MultipartFile file)
            throws IOException {

        // ✅ SAFE upload directory (outside src)
        String uploadDir = System.getProperty("user.dir") + "/uploads/";

        File directory = new File(uploadDir);
        if (!directory.exists()) {
            directory.mkdirs(); // create folder if not exists
        }

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        File saveFile = new File(uploadDir + fileName);

        file.transferTo(saveFile);

        Certificate certificate = new Certificate();
        certificate.setImagePath("/uploads/" + fileName);

        repository.save(certificate);

        return "redirect:/";
    }
}
