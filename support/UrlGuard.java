package com.quicklink.support;

import com.quicklink.support.Errors.BadRequestException;

import java.net.InetAddress;
import java.net.URI;
import java.util.regex.Pattern;

public final class UrlGuard {
  private UrlGuard(){}
  private static final Pattern HTTP = Pattern.compile("^https?$", Pattern.CASE_INSENSITIVE);

  public static String normalizeAndValidate(String raw) {
    String t = raw == null ? "" : raw.trim();
    URI u;
    try { u = URI.create(t); } catch (Exception e) { throw new BadRequestException("Invalid URL"); }

    if (u.getScheme() == null || !HTTP.matcher(u.getScheme()).matches())
      throw new BadRequestException("Only http/https URLs are allowed");

    if (u.getHost() == null) throw new BadRequestException("Host required");
    try {
      InetAddress addr = InetAddress.getByName(u.getHost());
      if (addr.isAnyLocalAddress() || addr.isLoopbackAddress() || addr.isLinkLocalAddress() || addr.isSiteLocalAddress())
        throw new BadRequestException("Target host not allowed");
    } catch (Exception e) {
      throw new BadRequestException("Cannot resolve host");
    }

    // Keep as-is (don’t over-normalize). Strip fragments:
    if (u.getFragment() != null) {
      u = URI.create(u.toString().replace("#"+u.getFragment(), ""));
    }
    return u.toString();
  }
}
