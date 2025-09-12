package com.quicklink.core;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name = "links")
public class Link {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(unique = true, nullable = false, length = 16)
  private String code;

  @Column(name="original_url", nullable = false, columnDefinition = "text")
  private String originalUrl;

  @Column(name="created_at", nullable = false)
  private Instant createdAt = Instant.now();

  @Column(name="click_count", nullable = false)
  private long clickCount = 0;

  @Column(name="last_accessed")
  private Instant lastAccessed;

  public Link() {}
  public Link(String code, String originalUrl) { this.code = code; this.originalUrl = originalUrl; }

  // getters/setters
  public Long getId() { return id; }
  public String getCode() { return code; }
  public void setCode(String code) { this.code = code; }
  public String getOriginalUrl() { return originalUrl; }
  public void setOriginalUrl(String u) { this.originalUrl = u; }
  public Instant getCreatedAt() { return createdAt; }
  public long getClickCount() { return clickCount; }
  public void setClickCount(long c) { this.clickCount = c; }
  public Instant getLastAccessed() { return lastAccessed; }
  public void setLastAccessed(Instant t) { this.lastAccessed = t; }
}
