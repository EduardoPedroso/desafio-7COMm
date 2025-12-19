package tests.api.stubs;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class DashboardStub {
    public static void forbiddenForVisitor() {
        stubFor(get(urlEqualTo("/api/dashboard"))
                .withHeader("Authorization", containing("fake-jwt-token-visitor"))
                .willReturn(aResponse()
                        .withStatus(403)
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"message\":\"Access denied for this user profile\"}")));
    }
}