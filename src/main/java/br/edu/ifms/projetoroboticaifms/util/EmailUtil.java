package br.edu.ifms.projetoroboticaifms.util;

import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class EmailUtil {

  private static final String SMTP_HOST = "sandbox.smtp.mailtrap.io";
  private static final String SMTP_PORT = "2525";
  private static final String SMTP_USER = "ab6179b93c2f33";
  private static final String SMTP_PASS = "bb072fef13e33d";
  private static final String REMETENTE = "nao-responda@robotica.ifms.edu.br";

  private EmailUtil() {}

  public static void enviarLinkRedefinicao(String destinatario, String nome, String linkRedefinicao)
      throws MessagingException {
    System.out.println("[E-MAIL DE TESTE] Para: " + destinatario + " | Link: " + linkRedefinicao);

    Properties props = new Properties();
    props.put("mail.smtp.host", SMTP_HOST);
    props.put("mail.smtp.port", SMTP_PORT);
    props.put("mail.smtp.auth", "true");
    props.put("mail.smtp.starttls.enable", "true");

    Session session =
        Session.getInstance(
            props,
            new Authenticator() {
              @Override
              protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(SMTP_USER, SMTP_PASS);
              }
            });

    MimeMessage message = new MimeMessage(session);
    message.setFrom(new InternetAddress(REMETENTE));
    message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
    message.setSubject("Redefinição de senha - Portal Robótica IFMS", "UTF-8");

    String corpo =
        "Olá, "
            + nome
            + ".\n\n"
            + "Recebemos uma solicitação para redefinir sua senha no Portal de Robótica do IFMS.\n"
            + "Acesse o link abaixo (válido por 30 minutos e de uso único):\n\n"
            + linkRedefinicao
            + "\n\n"
            + "Caso não tenha solicitado esta alteração, ignore este e-mail.";

    message.setText(corpo, "UTF-8");
    Transport.send(message);
  }
}

/*
package br.edu.ifms.projetoroboticaifms.util;

import java.util.Properties;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class EmailUtil {

  // Porta padrão do MailHog / Mailpit (altere para "25" se usar Papercut SMTP)
  private static final String SMTP_HOST = "localhost";
  private static final String SMTP_PORT = "1025";
  private static final String REMETENTE = "nao-responda@robotica.ifms.edu.br";

  private EmailUtil() {}

  public static void enviarLinkRedefinicao(String destinatario, String nome, String linkRedefinicao)
      throws MessagingException {
    System.out.println("[E-MAIL DE TESTE] Para: " + destinatario + " | Link: " + linkRedefinicao);

    Properties props = new Properties();
    props.put("mail.smtp.host", SMTP_HOST);
    props.put("mail.smtp.port", SMTP_PORT);
    props.put("mail.smtp.auth", "false");

    Session session = Session.getInstance(props);

    MimeMessage message = new MimeMessage(session);
    message.setFrom(new InternetAddress(REMETENTE));
    message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
    message.setSubject("Redefinição de senha - Portal Robótica IFMS", "UTF-8");

    String corpo =
        "Olá, "
            + nome
            + ".\n\n"
            + "Recebemos uma solicitação para redefinir sua senha no Portal de Robótica do IFMS.\n"
            + "Acesse o link abaixo (válido por 30 minutos e de uso único):\n\n"
            + linkRedefinicao
            + "\n\n"
            + "Caso não tenha solicitado esta alteração, ignore este e-mail.";

    message.setText(corpo, "UTF-8");
    Transport.send(message);
  }
}*/