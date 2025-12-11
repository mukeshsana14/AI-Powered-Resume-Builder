package com.resumeBuilder.service;


import java.io.ByteArrayOutputStream;

import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
import com.resumeBuilder.entity.UserProfile;

@Service
public class PdfService {

    private final TemplateEngine templateEngine;

    public PdfService(TemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }

    public byte[] generatePdf(UserProfile profile, String templateName) {
        Context ctx = new Context();
        ctx.setVariable("fullName", profile.getFullName());
        ctx.setVariable("email", profile.getEmail());
        ctx.setVariable("phone", profile.getPhone());
        ctx.setVariable("summary", profile.getSummary());
        ctx.setVariable("skills", profile.getSkills());
        ctx.setVariable("experience", profile.getExperience());
        ctx.setVariable("customSections", profile.getCustomSections());

        String html = templateEngine.process(templateName, ctx);

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.withHtmlContent(html, null);
            builder.toStream(baos);
            builder.run();
            return baos.toByteArray();
        } catch (Exception e) {
            throw new RuntimeException("Failed to create PDF", e);
        }
    }
}
