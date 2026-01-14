package com.example;



import org.junit.jupiter.api.Test;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.junit.jupiter.api.Assertions.*;

class AuthTest extends BaseTest {

    @Test
    void successfulLogin() {

        wireMockServer.stubFor(post("/auth")
                .willReturn(aResponse().withStatus(200)));


        var response = sendRequest("A1B2C3D4E5F6G7H8I9J0K1L2M3N4O5P6Q", "LOGIN");


        assertEquals(200, response.statusCode());
        assertEquals("OK", response.jsonPath().getString("result"));
    }

    @Test
    void loginWhenExternalServiceFails() {
        wireMockServer.stubFor(post("/auth")
                .willReturn(aResponse().withStatus(500)));

        var response = sendRequest("A1B2C3D4E5F6G7H8I9J0K1L2M3N4O5P6Q", "LOGIN");

        assertEquals("ERROR", response.jsonPath().getString("result"));
    }

    @Test
    void loginWithInvalidToken() {
        var response = sendRequest("short", "LOGIN");

        assertEquals("ERROR", response.jsonPath().getString("result"));
    }
}