package com.quicklink.core;

import jakarta.persistence.*;
import java.time.Instant;

@Entity @Table(name="idempotency_keys")
public class IdempotencyKey {
  @Id
  private String key;

  @Column(name="request_hash", nullable=false)
  private String requestHash;

  @Column(name="response_code", nullable=false)
  private String responseCode;

  @Column(name="created_at", nullable=false)
  private Instant createdAt = Instant.now();

  public IdempotencyKey() {}
  public IdempotencyKey(String key, String requestHash, String responseCode) {
    this.key = key; this.requestHash = requestHash; this.responseCode = responseCode;
  }

  public String getKey() { return key; }
  public String getRequestHash() { return requestHash; }
  public String getResponseCode() { return responseCode; }
  public Instant getCreatedAt() { return createdAt; }
}
