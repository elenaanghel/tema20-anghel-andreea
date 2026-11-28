package com.hapifyme.api.utils;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.awaitility.Awaitility.await;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicReference;

public class ApiPoller {

    public static String waitForConfirmationToken(
            String baseUrl,
            String apiKey,
            int userId) {

        AtomicReference<String> token =
                new AtomicReference<>();

        await()
                .atMost(Duration.ofSeconds(30))
                .pollInterval(Duration.ofSeconds(2))
                .until(() -> {

                    Response response = given()
                            .baseUri(baseUrl)
                            .queryParam("api_key", apiKey)
                            .queryParam("user_id", userId)
                            .get("/user/retrieve_token.php");

                    if (response.statusCode() == 200) {
                        String retrievedToken =
                                response.jsonPath()
                                        .getString("confirmation_token");

                        if (retrievedToken != null
                                && !retrievedToken.isBlank()) {

                            token.set(retrievedToken);
                            return true;
                        }
                    }

                    return false;
                });

        return token.get();
    }
}