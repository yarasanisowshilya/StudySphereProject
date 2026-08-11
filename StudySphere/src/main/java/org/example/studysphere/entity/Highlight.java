package org.example.studysphere.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "highlights")
public class Highlight extends BaseEntity {



    @Column(columnDefinition = "TEXT", nullable = false)
    private String highlightedText;

    @Column(nullable = false)
    private String pageTitle;

    @Column(length = 2000, nullable = false)
    private String pageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Highlight() {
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}