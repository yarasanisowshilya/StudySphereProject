package org.example.studysphere.dto.request;

import jakarta.validation.constraints.NotBlank;

public class SaveHighlightRequest {

    @NotBlank(message = "Highlighted text is required")
    private String highlightedText;

    @NotBlank(message = "Page title is required")
    private String pageTitle;

    @NotBlank(message = "Page URL is required")
    private String pageUrl;

    public SaveHighlightRequest() {
    }

    public String getHighlightedText() {
        return highlightedText;
    }

    public void setHighlightedText(String highlightedText) {
        this.highlightedText = highlightedText;
    }

    public String getPageTitle() {
        return pageTitle;
    }

    public void setPageTitle(String pageTitle) {
        this.pageTitle = pageTitle;
    }

    public String getPageUrl() {
        return pageUrl;
    }

    public void setPageUrl(String pageUrl) {
        this.pageUrl = pageUrl;
    }
}