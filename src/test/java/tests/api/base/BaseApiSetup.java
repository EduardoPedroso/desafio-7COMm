package tests.api.base;

import com.github.tomakehurst.wiremock.WireMockServer;
import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import java.io.IOException;
import java.util.Properties;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public abstract class BaseApiSetup {

    protected static Properties properties = new Properties();
    protected static WireMockServer wireMockServer;

    @BeforeAll
    static void globalSetup() throws IOException {

        properties.load(BaseApiSetup.class.getClassLoader().getResourceAsStream("test.properties"));

        wireMockServer = new WireMockServer(8089);
        wireMockServer.start();
        configureFor("localhost", 8089);

        RestAssured.baseURI = properties.getProperty("base.url");
    }

    @BeforeEach
    void resetWireMock() {
        reset();
        resetAllScenarios();
    }

    @AfterAll
    static void tearDown() {
        if (wireMockServer != null) {
            wireMockServer.stop();
        }
    }
}
