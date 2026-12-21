import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class LoginTests extends TestBase {

    @Test
    void successfullLoginTest() {
        open("/login");
        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("password1").pressEnter();
        $("[data-testid=welcome-message]").shouldBe(text("Welcome, user1"));
    }

    @Test
    void wrongPasswordTest() {
        open("/login");
        $("[data-testid=login-input]").setValue("user1");
        $("[data-testid=password-input]").setValue("WRONGPASS").pressEnter();
        $("[data-testid=error-message]").shouldBe(text("Wrong login or password"));
    }

    @Test
    void wrongLoginTest() {
        open("/login");
        $("[data-testid=login-input]").setValue("nouser2");
        $("[data-testid=password-input]").setValue("password1").pressEnter();
        $("[data-testid=error-message]").shouldBe(text("Wrong login or password"));
    }

    @Test
    void emptyPasswordTest() {
        open("/login");
        $("[data-testid=login-input]").setValue("user1").pressEnter();
        $("[data-testid=error-message]").shouldBe(text("Password is required (minimum 6 characters)"));
    }

    @Test
    void emptyLoginTest() {
        open("/login");
        $("[data-testid=password-input]").setValue("password1").pressEnter();
        $("[data-testid=error-message]").shouldBe(text("Login is required (minimum 3 characters)"));
    }

    @Test
    void caseInsensitiveTest() {
        open("/login");
        $("[data-testid=login-input]").setValue("User1");
        $("[data-testid=password-input]").setValue("password1").pressEnter();
        $("[data-testid=error-message]").shouldBe(text("Wrong login or password"));
    }
}