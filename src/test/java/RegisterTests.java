import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class RegisterTests {

    @Test
    @Disabled("TODO: add randomize user generation")
    void successRegisterTest() {
        open("/register");

        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();

        $("[data-testid=welcome-message]").shouldBe(text("Welcome, user1"));

        closeWebDriver();
    }
@Test
    void alreadyExistingUserTest() {
        open("/register");

        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();

        $("[data-testid=register-error-message]").shouldBe(text("Username already taken"));

        closeWebDriver();
    }

}
