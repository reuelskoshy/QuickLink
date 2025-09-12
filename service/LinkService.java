package com.quicklink.service;

import com.quicklink.core.*;
import com.quicklink.support.Errors.*;
import com.quicklink.support.HashUtil;
import com.quicklink.support.UrlGuard;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Objects;
import java.util.Optional;

@Service
public class LinkService {
  private static final String ALPH = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
  private static final SecureRandom RNG = new SecureRandom();

  private final LinkRepo links;
  private final IdemRepo idems;

  public LinkService(LinkRepo links, IdemRepo idems) {
    this.links = links; this.idems = idems;
  }

  public record Shortened(String code, String shortUrl) {}

  public Shortened shorten(String url, String alias, String publicBase, String idemKey) {
    String normalized = UrlGuard.normalizeAndValidate(url);
    String reqHash = HashUtil.sha256(normalized + "|" + Objects.toString(alias, ""));

    if (idemKey != null && !idemKey.isBlank()) {
      Optional<IdempotencyKey> hit = idems.findById(idemKey);
      if (hit.isPresent()) {
        IdempotencyKey k = hit.get();
        if (!k.getRequestHash().equals(reqHash))
          throw new ConflictException("Idempotency key reused with different request");
        String code = k.getResponseCode();
        return new Shortened(code, publicBase + "/" + code);
      }
    }

    String code = (alias != null && !alias.isBlank()) ? alias : generateUniqueCode(6);
    if (alias != null && links.existsByCode(code))
      throw new BadRequestException("Alias already taken");

    Link link = new Link(code, normalized);
    links.save(link);

    if (idemKey != null && !idemKey.isBlank()) {
      idems.save(new IdempotencyKey(idemKey, reqHash, code));
    }
    return new Shortened(code, publicBase + "/" + code);
  }

  @Transactional
  public URI resolve(String code) {
    Link link = links.findByCode(code).orElseThrow(() -> new NotFoundException("Unknown code"));
    link.setClickCount(link.getClickCount()+1);
    link.setLastAccessed(Instant.now());
    return URI.create(link.getOriginalUrl());
  }

  private String generateUniqueCode(int len) {
    for (int i = 0; i < 5; i++) {
      String c = randomCode(len);
      if (!links.existsByCode(c)) return c;
    }
    return randomCode(len + 1);
  }
  private String randomCode(int len) {
    StringBuilder sb = new StringBuilder(len);
    for (int i=0;i<len;i++) sb.append(ALPH.charAt(RNG.nextInt(ALPH.length())));
    return sb.toString();
  }
}
