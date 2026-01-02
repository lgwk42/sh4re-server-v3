package com.process.sh4re.domain.auth.infrastructure.security.crypto;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class CryptoService {

  private static final String ALGORITHM = "AES";
  private final SecretKey secretKey;

  public CryptoService(@Value("${crypto.key}") String key) {
    byte[] keyBytes = key.getBytes(StandardCharsets.UTF_8);
    this.secretKey = new SecretKeySpec(keyBytes, ALGORITHM);
  }

  public String encrypt(String plain) {
    try {
      Cipher cipher = Cipher.getInstance(ALGORITHM);
      cipher.init(Cipher.ENCRYPT_MODE, secretKey);
      return Base64.getEncoder().encodeToString(
          cipher.doFinal(plain.getBytes(StandardCharsets.UTF_8))
      );
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }

  public String decrypt(String encrypted) {
    try {
      Cipher cipher = Cipher.getInstance(ALGORITHM);
      cipher.init(Cipher.DECRYPT_MODE, secretKey);
      return new String(
          cipher.doFinal(Base64.getDecoder().decode(encrypted)),
          StandardCharsets.UTF_8
      );
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }
}
