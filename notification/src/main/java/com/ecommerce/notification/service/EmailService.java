package com.ecommerce.notification.service;



import com.ecommerce.notification.dto.ResponseUtilisateur;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;


import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendConfirmation(ResponseUtilisateur user) throws Exception {
        ClassPathResource ress=new ClassPathResource("templates/email.html");
        String html=new String(ress.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        html=html.replace("{name}",user.getNom());
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

        helper.setFrom("votre@gmail.com");
        helper.setTo(user.getEmail());
        helper.setSubject("Confirmation de votre commande");
        helper.setText(html, true);

        mailSender.send(message);
    }
    public void sendResetCode(
            String email,
            String code
    ) {

        try {

            MimeMessage message =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(
                            message,
                            true,
                            "UTF-8"
                    );

            helper.setTo(email);

            helper.setSubject(
                    "Réinitialisation du mot de passe"
            );

            String html =
                    loadHtmlTemplate(code);

            helper.setText(html, true);

            mailSender.send(message);

        } catch (Exception e) {

            throw new RuntimeException(
                    "Erreur lors de l'envoi du mail"
            );
        }
    }

    private String loadHtmlTemplate(

            String code
    ) throws IOException {

        ClassPathResource resource =
                new ClassPathResource(
                        "templates/reset-password.html"
                );

        String html = new String(
                resource.getInputStream().readAllBytes(),
                StandardCharsets.UTF_8
        );

        return html.replace("{{CODE}}", code);
    }
}