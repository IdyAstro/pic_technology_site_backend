package net.pic_technology.pic_technology_site_backend.facebook;

import lombok.extern.slf4j.Slf4j;
import net.pic_technology.pic_technology_site_backend.actuality.Actuality;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.net.http.HttpHeaders;

@Slf4j
@Service
public class FacebookService {

    private static final String BASE_URL = "https://graph.facebook.com/v24.0/";

    @Value("${facebook.page.id}")
    private String pageId;

    @Value("${facebook.page.token}")
    private String pageAccessToken;

    // URL publique
    @Value("${app.public.base-url}")
    private String publicBaseUrl;

    public void publishActuality(Actuality actuality) {

        try {
            String message = actuality.getNom() + "\n\n" + actuality.getContent();

            RestTemplate restTemplate = new RestTemplate();
            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();

            String endpoint;

            //  Publication AVEC image
            if (actuality.getImageUrl() != null && !actuality.getImageUrl().isEmpty()) {
                endpoint = BASE_URL + pageId + "/photos";
                body.add("url", publicBaseUrl + actuality.getImageUrl());
                body.add("caption", message);
            }
            //  Publication SANS image
            else {
                endpoint = BASE_URL + pageId + "/feed";
                body.add("message", message);
            }

            body.add("access_token", pageAccessToken);

            restTemplate.postForObject(endpoint, body, String.class);

            log.info("Publication Facebook réussie");
            log.info("Facebook publish with pageId={} image={}", pageId, actuality.getImageUrl());


        } catch (Exception e) {
            log.error("Erreur publication Facebook : {}", e.getMessage(), e);
        }
    }
}