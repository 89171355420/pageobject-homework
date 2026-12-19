package asserts;

import pages.LoginPage;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

public class LoginPageAssert {

    public static void loginFieldVisible(LoginPage page) {
        page.loginInput.shouldBe(visible);
    }

    public static void passwordFieldVisible(LoginPage page) {
        page.passwordInput.shouldBe(visible);
    }

    public static void loginButtonVisible(LoginPage page) {
        page.loginButton.shouldBe(visible);
    }

    public static void loginFieldContainsText(LoginPage page, String login) {
        page.loginInput.shouldHave(value(login));
    }

    public static void passwordFieldContainsText(LoginPage page, String password) {
        page.passwordInput.shouldHave(value(password));
    }
}
