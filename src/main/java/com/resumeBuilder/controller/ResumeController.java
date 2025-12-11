package com.resumeBuilder.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.resumeBuilder.dto.ResumeDTO;
import com.resumeBuilder.entity.UserProfile;
import com.resumeBuilder.service.OpenAIService;
import com.resumeBuilder.service.PdfService;
import com.resumeBuilder.service.UserProfileService;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {
	
    private final UserProfileService profileService;
    private final OpenAIService openAIService;
    private final PdfService pdfService;

    public ResumeController(UserProfileService profileService, OpenAIService openAIService, PdfService pdfService) {
        this.profileService = profileService;
        this.openAIService = openAIService;
        this.pdfService = pdfService;
    }

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody ResumeDTO dto) {
        UserProfile saved = profileService.saveFromDto(dto);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/by-email")
    public ResponseEntity<?> byEmail(@RequestParam String email) {
        UserProfile p = profileService.getByEmail(email);
        if (p == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(p);
    }

    @GetMapping("/generate-summary")
    public ResponseEntity<String> generateSummary(@RequestParam(required = false) String role,
                                                  @RequestParam(required = false) String skills) {
        String s = openAIService.generateSummary(role, skills);
        return ResponseEntity.ok(s);
    }

    @GetMapping("/pdf")
    public ResponseEntity<byte[]> downloadPdf(@RequestParam String email,
                                              @RequestParam(defaultValue = "template1") String template) {
        UserProfile p = profileService.getByEmail(email);
        if (p == null) return ResponseEntity.notFound().build();
        byte[] pdf = pdfService.generatePdf(p, template);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDisposition(ContentDisposition.inline().filename(p.getFullName()+"-resume.pdf").build());
        return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
    }
}
