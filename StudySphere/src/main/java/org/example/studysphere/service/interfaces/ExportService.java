package org.example.studysphere.service.interfaces;

public interface ExportService {

    byte[] exportHighlightsToPdf(String email);

    byte[] exportHighlightsToWord(String email);

}