package com.example.airesumescreening.service;

import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;

@Service
public class ResumeService {

    private static final List<String> KEYWORDS = Arrays.asList("Java", "Spring Boot", "MySQL", "REST", "API","python");

    public String parseResume(MultipartFile file) {
        Tika tika = new Tika();
        try {
            return tika.parseToString(file.getInputStream());
        } catch (IOException | TikaException e) {
            return "Failed to parse resume.";
        }
    }

    public List<String> matchKeywords(String text) {
        List<String> matched = new ArrayList<>();
        for (String keyword : KEYWORDS) {
            if (text.toLowerCase().contains(keyword.toLowerCase())) {
                matched.add(keyword);
            }
        }
        return matched;
    }
}