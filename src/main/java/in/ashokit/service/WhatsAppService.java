
package in.ashokit.service;

import in.ashokit.config.OpenWAConfig;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class WhatsAppService {

    private final OpenWAConfig openWAConfig;
    private final RestTemplate restTemplate;

    public WhatsAppService(OpenWAConfig openWAConfig) {
        this.openWAConfig = openWAConfig;
        this.restTemplate = new RestTemplate();
    }

    public void sendMessage(String phoneNumber, String message) {

        // 1. Prepare OpenWA API URL
        String url = openWAConfig.getBaseUrl()
                + "/api/sessions/"
                + openWAConfig.getSessionId()
                + "/messages/send-text";

        // 2. Prepare HTTP headers
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-API-Key", openWAConfig.getApiKey());
        headers.setContentType(MediaType.APPLICATION_JSON);

        // 3. Normalize phone number
        String normalizedPhone = phoneNumber.replaceAll("\\D", "");

        if (normalizedPhone.length() == 10) {
            normalizedPhone = "91" + normalizedPhone;
        }

        // 4. Create WhatsApp chat ID
        String chatId = normalizedPhone + "@c.us";

        // 5. Prepare request body
        Map<String, String> requestBody = Map.of(
                "chatId", chatId,
                "text", message
        );

        // 6. Create HTTP request
        HttpEntity<Map<String, String>> request =
                new HttpEntity<>(requestBody, headers);

        // 7. Send WhatsApp message
        restTemplate.postForEntity(url, request, String.class);
    }
}
