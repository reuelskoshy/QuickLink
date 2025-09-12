package com.quicklink.api;

import com.quicklink.api.dto.ShortenRequest;
import com.quicklink.api.dto.ShortenResponse;
import com.quicklink.service.LinkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class LinkController {
  private final LinkService svc;

  @Value("${app.publicBase}") String publicBase;

  public LinkController(LinkService svc){ this.svc = svc; }

  @Operation(summary="Create a short link", responses={
      @ApiResponse(responseCode="201", description="Created"),
      @ApiResponse(responseCode="400", description="Invalid URL / alias"),
      @ApiResponse(responseCode="409", description="Idempotency conflict")
  })
  @PostMapping("/api/shorten")
  public ResponseEntity<ShortenResponse> shorten(
      @Valid @RequestBody ShortenRequest req,
      @RequestHeader(value="Idempotency-Key", required=false) String idemKey) {

    var out = svc.shorten(req.url(), req.alias(), publicBase, idemKey);
    var body = new ShortenResponse(out.shortUrl(), out.code());
    return ResponseEntity.created(URI.create(out.shortUrl())).body(body);
  }

  @Operation(summary="Follow a short code")
  @GetMapping("/{code}")
  public ResponseEntity<Void> redirect(@PathVariable String code) {
    URI target = svc.resolve(code);
    // choose 302 for mutable mapping; for immutable, consider 308
    return ResponseEntity.status(302).location(target).build();
  }
}
