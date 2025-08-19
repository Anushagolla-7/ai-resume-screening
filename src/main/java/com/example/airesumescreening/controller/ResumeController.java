package com.example.airesumescreening.controller;

import com.example.airesumescreening.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

   
   
        @GetMapping("/")
        public String uploadForm() {
            return "upload";
        }

        @GetMapping("/upload") 
        public String showUploadPage() {
            return "upload";
        }

        
    

    @PostMapping("/upload")
    public String handleFileUpload(@RequestParam("file") MultipartFile file, Model model) {
        String parsedText = resumeService.parseResume(file);
        model.addAttribute("parsedText", parsedText);
        model.addAttribute("matches", resumeService.matchKeywords(parsedText));
        return "result";
    }
}