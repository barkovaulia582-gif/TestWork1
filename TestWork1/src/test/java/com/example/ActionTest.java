package com.example;

import org.junit.jupiter.api.Test;
import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.junit.jupiter.api.Assertions.*;

class ActionTest extends BaseTest {

    @Test
    void successfulActionAfterLogin() {

        wireMockServer.stubFor(post("/auth").willReturn(aResponse().withStatus(200)));
        sendRequest("A1B2C3D4E5F6G7H8I9J0K1L2M3N4O5P6Q", "LOGIN");


        wireMockServer.stubFor(post("/doAction").willReturn(aResponse().withStatus(200)));
        var response = sendRequest("A1B2C3D4E5F6G7H8I9J0K1L2M3N4O5P6Q", "ACTION");

        assertEquals("OK", response.jsonPath().getString("result"));
    }

    @Test
    void actionWithoutLoginShouldFail() {
        var response = sendRequest("A1B2C3D4E5F6G7H8I9J0K1L2M3N4O5P6Q", "ACTION");

        assertEquals("ERROR", response.jsonPath().getString("result"));
    }
}