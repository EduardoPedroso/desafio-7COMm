package tests.api.stubs;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static com.github.tomakehurst.wiremock.stubbing.Scenario.STARTED;

public class LoginStub {

    public static void userProfileSuccess() {
        stubFor(post(urlEqualTo("/api/login"))
                .withRequestBody(containing("user_teste"))
                .withRequestBody(containing("senha123"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                                    {
                                      "token": "fake-jwt-token-user",
                                      "profile": "USER"
                                    }
                                """)));
    }

    public static void visitorProfileSuccess() {
        stubFor(post(urlEqualTo("/api/login"))
                .withRequestBody(containing("visitor_teste"))
                .withRequestBody(containing("senha123"))
                .willReturn(aResponse()
                        .withStatus(200)
                        .withHeader("Content-Type", "application/json")
                        .withBody("""
                                    {
                                      "token": "fake-jwt-token-visitor",
                                      "profile": "VISITOR"
                                    }
                                """)));
    }

    private static final String SCENARIO = "Login Block After 3 Attempts";

    public static void invalidData() {

        stubFor(post(urlEqualTo("/api/login"))
                .inScenario(SCENARIO)
                .whenScenarioStateIs(STARTED)
                .withRequestBody(containing("user_teste"))
                .withRequestBody(containing("senha_errada"))
                .willReturn(aResponse()
                        .withStatus(401)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Invalid credentials\"}"))
                .willSetStateTo("SECOND_ATTEMPT"));

        stubFor(post(urlEqualTo("/api/login"))
                .inScenario(SCENARIO)
                .whenScenarioStateIs("SECOND_ATTEMPT")
                .withRequestBody(containing("user_teste"))
                .withRequestBody(containing("senha_errada"))
                .willReturn(aResponse()
                        .withStatus(401)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Invalid credentials\"}"))
                .willSetStateTo("THIRD_ATTEMPT"));

        stubFor(post(urlEqualTo("/api/login"))
                .inScenario(SCENARIO)
                .whenScenarioStateIs("THIRD_ATTEMPT")
                .withRequestBody(containing("user_teste"))
                .withRequestBody(containing("senha_errada"))
                .willReturn(aResponse()
                        .withStatus(401)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Invalid credentials\"}"))
                .willSetStateTo("BLOCKED"));

        stubFor(post(urlEqualTo("/api/login"))
                .inScenario(SCENARIO)
                .whenScenarioStateIs("BLOCKED")
                .withRequestBody(containing("user_teste"))
                .withRequestBody(containing("senha123"))
                .willReturn(aResponse()
                        .withStatus(423)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Too many failed login attempts\"}")));
    }
}