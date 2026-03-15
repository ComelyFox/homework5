package org.example.email;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${app.email.from}")
    private String fromEmail;

    @Async
    public void sendAccountCreatedEmail(String toEmail) {
        sendEmail(toEmail, "Аккаунт создан", "Ваш аккаунт успешно создан.");
    }

    @Async
    public void sendAccountDeletedEmail(String toEmail) {
        sendEmail(toEmail, "Аккаунт удалён", "Ваш аккаунт был удалён.");
    }

    private void sendEmail(String toEmail, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }
}
