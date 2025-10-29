package fi.solita.clamav;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * These tests assume a clamav-rest container is running and responding locally.
 */
@Disabled("Requires a running ClamAV REST container on localhost:8080")
public class PingTest {

    @Test
    void testPing() {
        RestTemplate restTemplate = new RestTemplate();
        String response = restTemplate.getForObject("http://localhost:8080", String.class);
        assertEquals("Clamd responding: true\n", response);
    }
}
