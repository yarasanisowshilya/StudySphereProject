package org.example.studysphere.service.interfaces;

import org.example.studysphere.dto.request.SaveHighlightRequest;
import org.example.studysphere.dto.response.HighlightResponse;

import java.util.List;

public interface HighlightService {

    HighlightResponse saveHighlight(SaveHighlightRequest request, String email);
    List<HighlightResponse> getAllHighlights(String email);
    void deleteHighlight(Long id, String email);
}