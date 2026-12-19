package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;

public class AdminPage {

    public final SelenideElement nameInput = $("#n-name");
    public final SelenideElement priceInput = $("#n-price");
    public final SelenideElement addButton = $("#add-btn");
    public final SelenideElement productsTable = $("#tbody");
    public final SelenideElement backLink = $("a[href='/']");
    public final ElementsCollection toasts = $$(".toast");

    public void typeName(String name) {
        nameInput.sendKeys(name);
    }

    public void typePrice(String price) {
        priceInput.sendKeys(price);
    }

    public void clickAdd() {
        addButton.click();
    }

    public void clickBackLink() {
        backLink.click();
    }

    public SelenideElement productRow(String name) {
        return $x("//tbody/tr[td//input[@value='" + name + "']]");
    }

    public SelenideElement updateButton(String name) {
        return productRow(name).$("button[data-action='update']");
    }

    // меняем имя и цену, жмем сохронить
    public void editProduct(String name, String newName, String newPrice) {
        SelenideElement row = productRow(name);
        row.$("input[type='text']").setValue(newName);
        row.$("input[type='number']").setValue(newPrice);
        row.$("button[data-action='update']").click();
    }

    public String getToastText() {
        return toasts.last().getText();
    }
}
