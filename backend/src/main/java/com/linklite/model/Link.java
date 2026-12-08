package com.linklite.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "links")
public class Link {

    @Id
    @Column(name = "code", length = 10)
    private String code;

    @Column(name = "long_url", nullable = false, length = 2048)
    private String longUrl;

    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private User owner;

    @Column(name = "click_count", nullable = false)
    private int clickCount;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "expires_at")
    private LocalDateTime expiresAt;

    public Link() {}

    public Link(String code, String longUrl, User owner, LocalDateTime expiresAt) {
        this.code = code;
        this.longUrl = longUrl;
        this.owner = owner;
        this.expiresAt = expiresAt;
        this.clickCount = 0;
        this.createdAt = LocalDateTime.now();
    }

    public String getCode() { return code; }
    public String getLongUrl() { return longUrl; }
    public User getOwner() { return owner; }
    public int getClickCount() { return clickCount; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getExpiresAt() { return expiresAt; }
}
