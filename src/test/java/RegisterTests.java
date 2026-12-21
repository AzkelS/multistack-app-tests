import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;

public class RegisterTests {

    //https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register

    //register-login-input
    //register-password-input
    //confirm-password-input
    //register-error-message

    @Test
    @Disabled("TODO: add randomize user generation")
    void successRegisterTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register");

        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();

        $("[data-testid=welcome-message]").shouldBe(text("Welcome, user1"));

        closeWebDriver();
    }
@Test
    void alreadyExistingUserTest() {
        open("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react/register");

        $("[data-testid=register-login-input]").setValue("user1");
        $("[data-testid=register-password-input]").setValue("password1");
        $("[data-testid=confirm-password-input]").setValue("password1").pressEnter();

        $("[data-testid=register-error-message]").shouldBe(text("Username already taken"));

        closeWebDriver();
    }

}
