package com.prueba.pruebaDes.Auth;

import com.prueba.pruebaDes.DTO.LoginDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
//import org.springframework.boot.web.server.LocalServerPort;
import org.springframework.http.*;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AuthTest {

    @LocalServerPort
    private int port = 8080; 

    @Autowired
    private TestRestTemplate restTemplate;

    private String createJwtToken() {
        // Aquí deberías generar un JWT real con tu JwtService
        LoginDTO lg = new LoginDTO();
        lg.setUsername("diego.santander");
        lg.setPassword("123456798");
        ResponseEntity<String> response = restTemplate.postForEntity("http://localhost:" + port + "/auth", lg, String.class);
        System.out.println("token generado " + response.getBody());
        return "Bearer " + response.getBody();
    }

    @Test
    void TokenUnauthorized() {
        ResponseEntity<String> response = restTemplate.getForEntity("http://localhost:" + port + "/actuator/test", String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
    }

    @Test
    void TokenOk() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", createJwtToken());
        HttpEntity<Void> request = new HttpEntity<>(headers);

        ResponseEntity<String> response =
                restTemplate.exchange("http://localhost:" + port + "/actuator/test", HttpMethod.GET, request, String.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }
}