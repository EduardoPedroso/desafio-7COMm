package tests.ui.tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tests.ui.base.BaseUiTest;
import tests.ui.pages.DashboardPage;
import tests.ui.pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

class LoginUiTest extends BaseUiTest {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @BeforeEach
    void setupTest() {
        loginPage = new LoginPage(driver, properties.getProperty("ui.base.url"));
        dashboardPage = new DashboardPage(driver);
        loginPage.open();
    }

    @Test
    void shouldLoginSuccessfullyWithValidUser() {
        loginPage.login("user_teste", "senha123");

        assertAll(
                () -> assertTrue(dashboardPage.getCurrentUrl().contains("/dashboard"), "Valid user must be redirected to dashboard"),
                () -> assertTrue(dashboardPage.isAtDashboard(), "Dashboard welcome should be visible after successful login")
        );
    }

    @Test
    void shouldBlockUserAfterThreeFailedAttempts() {

        for (int i = 0; i < 3; i++) {
            loginPage.login("user_teste", "senha_errada");
            assertEquals("Invalid credentials", loginPage.getErrorMessage(), "Invalid login attempt should show error message");
        }

        loginPage.login("user_teste", "senha123");

        assertTrue(loginPage.isAtLoginPage(), "User should remain on login page after being blocked");
        assertEquals("Too many failed login attempts", loginPage.getErrorMessage(), "Blocked user should see 'Too many failed login attempts'");
    }

    @Test
    void shouldNotAllowVisitorToAccessDashboard() {
        loginPage.login("visitor_teste", "senha123");

        assertTrue(loginPage.isAtLoginPage(), "Visitor should stay on login page");
        assertEquals("Access denied for this user profile", loginPage.getErrorMessage(), "Visitor should see 'Access denied for this user profile'");
    }
}
