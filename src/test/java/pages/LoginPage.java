package pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class LoginPage {

    public final SelenideElement loginInput = $("#username");
    public final SelenideElement passwordInput = $("#password");
    public final SelenideElement loginButton = $("form.login-form button[type='submit']");

    public void open() {
        Selenide.open("/login");
    }

    public void typeLogin(String login) {
        loginInput.sendKeys(login);
    }

    public void typePassword(String password) {
        passwordInput.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }
}
