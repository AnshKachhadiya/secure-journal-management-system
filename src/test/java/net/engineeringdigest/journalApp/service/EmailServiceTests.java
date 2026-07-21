package net.engineeringdigest.journalApp.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTests {

    @Autowired
    private EmailService emailService;

    @Test
    public void testSendEmail() {
        // You can replace these values with actual test values
        emailService.sendEmail("cdkachhadiyab50@gmail.com",
                "testing java mail how to send email from spring boot",
                "This is a test email sent from the EmailServiceTests class.");
    }


    /* this mail is used html file and also mime message */
//    @Test
//    public void testSendHtmlEmail() throws Exception {
//
//        emailService.sendHtmlEmail(
//                "cdkachhadiyab50@gmail.com",
//                "Internship Offer Letter"
//        );
//    }
}
