package cl.duoc.veterinaria.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JwtService {
  @Value("${app.jwt.secret}")
  private String secret;

  @Value("${app.jwt.issuer}")
  private String issuer;

  private SecretKey clave() {
    return Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret));
  }

  public Claims validar(String token) {
    Claims claims = Jwts.parser()
      .verifyWith(clave())
      .requireIssuer(issuer)
      .build()
      .parseSignedClaims(token)
      .getPayload();

    String tipo = claims.get("tipo", String.class);
    if ("refresh".equals(tipo) || (tipo != null && !"access".equals(tipo))) {
      throw new IllegalArgumentException("El token no es válido para acceder a la API.");
    }
    return claims;
  }
}
