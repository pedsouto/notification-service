package com.pedsouto.notificationservice.service;

import com.pedsouto.notificationservice.dto.TaskDto;
import com.pedsouto.notificationservice.exception.EmailException;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.time.format.DateTimeFormatter;

@Service
public class EmailService {

    private final JavaMailSender javaMailSender;
    private final TemplateEngine templateEngine;
    private final String senderEmail;
    private final String senderName;

    public EmailService(JavaMailSender javaMailSender, TemplateEngine templateEngine, @Value("${mail.sender.email}") String senderEmail, @Value("${mail.sender.name}") String senderName) {
        this.javaMailSender = javaMailSender;
        this.templateEngine = templateEngine;
        this.senderEmail = senderEmail;
        this.senderName = senderName;
    }

    public void sendEmail(TaskDto taskDto) {

        if (taskDto.eventDate() == null) {
            throw new EmailException("A data da tarefa não foi informada.");
        }

        try {
            MimeMessage message = javaMailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(message, true, StandardCharsets.UTF_8.name());

            helper.setFrom(new InternetAddress(senderEmail, senderName));
            helper.setTo(taskDto.userEmail());
            helper.setSubject("Notificação de tarefa");

            Context context = new Context();
            context.setVariable("taskName", taskDto.taskName());
            context.setVariable("eventDate", taskDto.eventDate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
            context.setVariable("description", taskDto.description());

            String emailContent = templateEngine.process("notification", context);

            helper.setText(emailContent, true);

            javaMailSender.send(message);

        } catch (MessagingException | UnsupportedEncodingException e) {
            throw new EmailException("Erro ao enviar o e-mail.", e);
        }
    }
}
