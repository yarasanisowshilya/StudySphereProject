package org.example.studysphere.service.impl;

import org.example.studysphere.dto.request.SaveHighlightRequest;
import org.example.studysphere.dto.response.HighlightResponse;
import org.example.studysphere.entity.Highlight;
import org.example.studysphere.entity.User;
import org.example.studysphere.repository.HighlightRepository;
import org.example.studysphere.repository.UserRepository;

import org.example.studysphere.service.interfaces.HighlightService;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class HighlightServiceImpl implements HighlightService {

    private final HighlightRepository highlightRepository;
    private final UserRepository userRepository;

    public HighlightServiceImpl(HighlightRepository highlightRepository,
                                UserRepository userRepository) {
        this.highlightRepository = highlightRepository;
        this.userRepository = userRepository;
    }

    @Override
    public HighlightResponse saveHighlight(SaveHighlightRequest request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Highlight highlight = new Highlight();

        highlight.setHighlightedText(request.getHighlightedText());
        highlight.setPageTitle(request.getPageTitle());
        highlight.setPageUrl(request.getPageUrl());
        highlight.setUser(user);

        Highlight savedHighlight = highlightRepository.save(highlight);

        HighlightResponse response = new HighlightResponse();

        response.setId(savedHighlight.getId());
        response.setHighlightedText(savedHighlight.getHighlightedText());
        response.setPageTitle(savedHighlight.getPageTitle());
        response.setPageUrl(savedHighlight.getPageUrl());
        response.setCreatedAt(savedHighlight.getCreatedAt());

        return response;
    }
    @Override
    public List<HighlightResponse> getAllHighlights(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<Highlight> highlights = highlightRepository.findByUser(user);

        return highlights.stream().map(highlight -> {

            HighlightResponse response = new HighlightResponse();

            response.setId(highlight.getId());
            response.setHighlightedText(highlight.getHighlightedText());
            response.setPageTitle(highlight.getPageTitle());
            response.setPageUrl(highlight.getPageUrl());
            response.setCreatedAt(highlight.getCreatedAt());

            return response;

        }).toList();
    }
    @Override
    public void deleteHighlight(Long id, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Highlight highlight = highlightRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Highlight not found"));

        highlightRepository.delete(highlight);

    }
}