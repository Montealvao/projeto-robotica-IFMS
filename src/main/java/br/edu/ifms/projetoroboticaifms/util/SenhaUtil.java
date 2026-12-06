package br.edu.ifms.projetoroboticaifms.util;

import org.mindrot.jbcrypt.BCrypt;

public final class SenhaUtil {

  private SenhaUtil() {}

  public static String gerarHash(String senhaPura) {
    if (senhaPura == null || senhaPura.isBlank()) {
      throw new IllegalArgumentException("A senha não pode ser vazia.");
    }
    return BCrypt.hashpw(senhaPura, BCrypt.gensalt(12));
  }

  public static boolean verificarSenha(String senhaPura, String senhaHash) {
    if (senhaPura == null || senhaHash == null || senhaHash.isBlank()) {
      return false;
    }
    return BCrypt.checkpw(senhaPura, senhaHash);
  }
}