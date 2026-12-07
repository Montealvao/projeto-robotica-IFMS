package br.edu.ifms.projetoroboticaifms.util;

import java.nio.charset.StandardCharsets;
import org.mindrot.jbcrypt.BCrypt;

public class SenhaUtil {

  public static final int TAMANHO_MINIMO = 8;
  public static final int MAX_BYTES_BCRYPT = 72;

  private SenhaUtil() {}

  public static String gerarHash(String senhaPura) {
    if (!senhaDentroDoLimiteBytes(senhaPura)) {
      throw new IllegalArgumentException("A senha excede o limite de 72 bytes do bcrypt.");
    }
    return BCrypt.hashpw(senhaPura, BCrypt.gensalt());
  }

  public static boolean verificar(String senhaDigitada, String hashArmazenado) {
    if (senhaDigitada == null
        || hashArmazenado == null
        || hashArmazenado.isBlank()
        || !senhaDentroDoLimiteBytes(senhaDigitada)) {
      return false;
    }
    try {
      return BCrypt.checkpw(senhaDigitada, hashArmazenado);
    } catch (IllegalArgumentException e) {
      return false;
    }
  }

  public static boolean senhaDentroDoLimiteBytes(String senha) {
    if (senha == null) {
      return false;
    }
    return senha.getBytes(StandardCharsets.UTF_8).length <= MAX_BYTES_BCRYPT;
  }

  public static boolean isSenhaValida(String senha) {
    if (senha == null
        || senha.length() < TAMANHO_MINIMO
        || !senhaDentroDoLimiteBytes(senha)) {
      return false;
    }

    boolean temLetra = false;
    boolean temNumero = false;
    for (int i = 0; i < senha.length(); i++) {
      char c = senha.charAt(i);
      if (Character.isLetter(c)) {
        temLetra = true;
      } else if (Character.isDigit(c)) {
        temNumero = true;
      }
    }
    return temLetra && temNumero;
  }
}