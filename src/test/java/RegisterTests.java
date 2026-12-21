import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class RegisterTests extends TestBase {

    @Test
    @Disabled("TODO: add randomize user generation")
    void successRegisterTest() {
        open("/register");
        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();
        $("[data-testid=welcome-message]").shouldBe(text("Welcome, user1"));

    }

    @Test
    void alreadyExistingUserTest() {
        open("/register");
        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();
        $("[data-testid=register-error-message]").shouldBe(text("Username already taken"));
    }

    @Test
    void shortUserTest() {
        open("/register");
        $("[data-testid=register-login-input]").setValue("us");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();
        $("[data-testid=register-error-message]").shouldBe(text("Login must be at least 3 characters"));
    }

    @Test
    void shortPasswordTest() {
        open("/register");
        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("pass1");
        $("[data-testid=confirm-password-input]").setValue("pass1").pressEnter();
        $("[data-testid=register-error-message]").shouldBe(text("Password must be at least 6 characters"));
    }

    @Test
    void emptyConfirmTest() {
        open("/register");
        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1").pressEnter();
        $("[data-testid=register-error-message]").shouldBe(text("Passwords do not match"));
    }

    @Test
    void confirmWrongPasswordTest() {
        open("/register");
        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("pass1").pressEnter();
        $("[data-testid=register-error-message]").shouldBe(text("Passwords do not match"));
    }

    @Test
    void emptyPasswordTest() {
        open("/register");
        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();
        $("[data-testid=register-error-message]").shouldBe(text("Password is required (minimum 6 characters)"));
    }

}
