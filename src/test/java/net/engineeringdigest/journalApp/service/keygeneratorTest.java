package net.engineeringdigest.journalApp.service;

import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.crypto.SecretKey;
import java.util.Base64;

@Disabled

@SpringBootTest
public class keygeneratorTest {

    @Test
    public void generateSecretKey() {

        SecretKey key = Keys.secretKeyFor(SignatureAlgorithm.HS256);

        String secret = Base64.getEncoder().encodeToString(key.getEncoded());

        System.out.println("Generated Secret Key: ");
        System.out.println(secret);
    }
}
