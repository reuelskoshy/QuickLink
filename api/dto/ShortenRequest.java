package com.quicklink.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ShortenRequest(
  @NotBlank String url,
  @Pattern(regexp = "^[0-9A-Za-z_-]{3,16}$", message="alias must be 3-16 chars 0-9A-Za-z_-")
  String alias
) {}
