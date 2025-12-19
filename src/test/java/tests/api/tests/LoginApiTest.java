package tests.api.tests;

import tests.api.base.BaseApiSetup;
import tests.api.routes.ApiEndpoints;
import tests.api.stubs.DashboardStub;
import tests.api.stubs.LoginStub;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class LoginApiTest extends BaseApiSetup {

    @Test
    void shouldReturn200WhenValidLoginWithUserProfile() {
        LoginStub.userProfileSuccess();

        Map<String, String> payload = Map.of(
                "username", "user_teste",
                "password", "senha123"
        );

        given().contentType(ContentType.JSON).body(payload)
                .when().post(ApiEndpoints.LOGIN)
                .then().statusCode(200).body("token", notNullValue()).body("profile", equalTo("USER"));
    }

    @Test
    void shouldReturn401WhenInvalidPassword() {
        LoginStub.invalidData();

        Map<String, String> payload = Map.of(
                "username", "user_teste",
                "password", "senha_errada"
        );

        given().contentType(ContentType.JSON).body(payload)
                .when().post(ApiEndpoints.LOGIN)
                .then().statusCode(401).body("message", equalTo("Invalid credentials"));
    }

    @Test
    void shouldReturn403WhenVisitorAccessRestrictedResource() {

        LoginStub.visitorProfileSuccess();
        DashboardStub.forbiddenForVisitor();

        String token =
                given().contentType(ContentType.JSON).body(Map.of(
                                "username", "visitor_teste",
                                "password", "senha123"
                        ))
                        .when().post(ApiEndpoints.LOGIN)
                        .then().statusCode(200).extract().path("token");

        given().header("Authorization", "Bearer " + token)
                .when().get(ApiEndpoints.DASHBOARD)
                .then().statusCode(403).body("message", equalTo("Access denied for this user profile"));
    }

    @Test
    void shouldReturn423WhenBlockedUser() {
        LoginStub.invalidData();

        Map<String, String> invalidPayload = Map.of(
                "username", "user_teste",
                "password", "senha_errada");

        Map<String, String> validPayload = Map.of(
                "username", "user_teste",
                "password", "senha123");

        for (int i = 0; i < 3; i++) {
            given().contentType(ContentType.JSON).body(invalidPayload)
                    .when().post(ApiEndpoints.LOGIN)
                    .then().statusCode(401);
        }

        given().contentType(ContentType.JSON).body(validPayload)
                .when().post(ApiEndpoints.LOGIN)
                .then().statusCode(423).body("message", equalTo("Too many failed login attempts"));
    }
}