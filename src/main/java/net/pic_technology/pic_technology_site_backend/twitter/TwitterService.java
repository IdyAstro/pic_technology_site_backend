package net.pic_technology.pic_technology_site_backend.twitter;

import com.github.scribejava.apis.TwitterApi;
import com.github.scribejava.core.builder.ServiceBuilder;
import com.github.scribejava.core.model.OAuth1AccessToken;
import com.github.scribejava.core.model.OAuthRequest;
import com.github.scribejava.core.model.Response;
import com.github.scribejava.core.model.Verb;
import com.github.scribejava.core.oauth.OAuth10aService;
import lombok.extern.slf4j.Slf4j;
import net.pic_technology.pic_technology_site_backend.actuality.Actuality;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
@Service
@Slf4j
public class TwitterService {

    private static final String TWITTER_API_URL = "https://api.twitter.com/2/tweets";

    @Value("${twitter.api-key}")
    private String apiKey;

    @Value("${twitter.api-secret}")
    private String apiSecret;

    @Value("${twitter.access-token}")
    private String accessToken;

    @Value("${twitter.access-token-secret}")
    private String accessTokenSecret;

    public void publishActuality(Actuality actuality) {
        try {
            String message = actuality.getNom() + "\n\n" + actuality.getContent();
            if (message.length() > 280) {
                message = message.substring(0, 277) + "...";
            }

            OAuth10aService service = new ServiceBuilder(apiKey)
                    .apiSecret(apiSecret)
                    .build(TwitterApi.instance());

            OAuth1AccessToken token =
                    new OAuth1AccessToken(accessToken, accessTokenSecret);

            OAuthRequest request =
                    new OAuthRequest(Verb.POST, TWITTER_API_URL);

            request.addHeader("Content-Type", "application/json");
            request.setPayload("{\"text\":\"" + message.replace("\"", "\\\"") + "\"}");

            service.signRequest(token, request);
            Response response = service.execute(request);

            if (response.getCode() == 201) {
                log.info("Publication Twitter réussie");
            } else {
                log.error("Twitter error {} : {}", response.getCode(), response.getBody());
            }

        } catch (Exception e) {
            log.error("Erreur publication Twitter", e);
        }
    }
}
