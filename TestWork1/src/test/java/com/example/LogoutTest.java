package com.example;

import org.junit.jupiter.api.Test;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.junit.jupiter.api.Assertions.*;

class LogoutTest extends BaseTest {

    @Test
    void successfulLogout() {

        wireMockServer.stubFor(post("/auth").willReturn(aResponse().withStatus(200)));
        sendRequest("A1B2C3D4E5F6G7H8I9J0K1L2M3N4O5P6Q", "LOGIN");


        var response = sendRequest("A1B2C3D4E5F6G7H8I9J0K1L2M3N4O5P6Q", "LOGOUT");

        assertEquals("OK", response.jsonPath().getString("result"));
    }
}