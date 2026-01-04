package com.process.sh4re.global.util;

import jakarta.servlet.http.Cookie;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CookieFactory {

  @Value("${jwt.access-token-expiration}")
  private int accessTokenExpiration;

  @Value("${jwt.refresh-token-expiration}")
  private int refreshTokenExpiration;

  public Cookie accessToken(String token) {
    Cookie cookie = new Cookie("ACCESS_TOKEN", token);
    cookie.setHttpOnly(false);
    cookie.setSecure(true);
    cookie.setPath("/");
    cookie.setMaxAge(accessTokenExpiration/1000);
    return cookie;
  }

  public Cookie refreshToken(String token) {
    Cookie cookie = new Cookie("REFRESH_TOKEN", token);
    cookie.setHttpOnly(true);
    cookie.setSecure(true);
    cookie.setPath("/");
    cookie.setMaxAge(refreshTokenExpiration/1000);
    return cookie;
  }
}
