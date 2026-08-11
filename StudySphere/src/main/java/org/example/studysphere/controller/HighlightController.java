package org.example.studysphere.controller;

import jakarta.validation.Valid;
import org.example.studysphere.dto.request.SaveHighlightRequest;
import org.example.studysphere.dto.response.HighlightResponse;

import org.example.studysphere.service.interfaces.ExportService;
import org.example.studysphere.service.interfaces.HighlightService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.example.studysphere.service.interfaces.ExportService;

import java.util.List;

@RestController
@RequestMapping("/api/highlights")
public class HighlightController {

    private final HighlightService highlightService;
    private final ExportService exportService;

    public HighlightController(HighlightService highlightService,
                               ExportService exportService) {

        this.highlightService = highlightService;
        this.exportService = exportService;

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HighlightResponse saveHighlight(
            @Valid @RequestBody SaveHighlightRequest request,
            Authentication authentication) {

        return highlightService.saveHighlight(
                request,
                authentication.getName()
        );
    }
    @GetMapping
    public List<HighlightResponse> getAllHighlights(Authentication authentication) {

        return highlightService.getAllHighlights(authentication.getName());

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteHighlight(
            @PathVariable Long id,
            Authentication authentication) {

        highlightService.deleteHighlight(id, authentication.getName());

    }
    @GetMapping("/export/pdf")
    public ResponseEntity<byte[]> exportPdf(Authentication authentication) {

        byte[] pdf = exportService.exportHighlightsToPdf(
                authentication.getName());

        return ResponseEntity.ok()

                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=highlights.pdf"
                )

                .contentType(MediaType.APPLICATION_PDF)

                .body(pdf);

    }
    @GetMapping("/export/word")
    public ResponseEntity<byte[]> exportWord(Authentication authentication) {

        byte[] word = exportService.exportHighlightsToWord(
                authentication.getName());

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=highlights.docx"
                )
                .contentType(
                        MediaType.parseMediaType(
                                "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                        )
                )
                .body(word);

    }
}