package net.engineeringdigest.journalApp.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.util.StreamUtils;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
@Slf4j
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String to, String subject, String body) {
        try {
            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setTo(to);
            mail.setSubject(subject);
            mail.setText(body);
            mailSender.send(mail);
            log.info("Email sent successfully");
        } catch (Exception e) {
            log.error("Error sending email: {}", e.getMessage());
        }
    }

//    /* this service is used for sending email using html file*/
//    public void sendHtmlEmail(String to, String subject)
//
//            throws MessagingException, IOException {
//        // Read HTML file from resources/templates
//        ClassPathResource resource = new ClassPathResource("templates/offer-letter.html");
//
//        String html = StreamUtils.copyToString(
//                resource.getInputStream(),
//                StandardCharsets.UTF_8
//        );
//
//        MimeMessage mimeMessage = mailSender.createMimeMessage();
//
//        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");
//        helper.setTo(to);
//        helper.setSubject(subject);
//        helper.setText(html, true);
//        mailSender.send(mimeMessage);
//
//        log.info("HTML Email sent successfully to {}", to);
//    }

}

