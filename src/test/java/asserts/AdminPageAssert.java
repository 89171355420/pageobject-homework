package asserts;

import pages.AdminPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

public class AdminPageAssert {

    public static void nameInputVisible(AdminPage page) {
        page.nameInput.shouldBe(visible);
    }

    public static void priceInputVisible(AdminPage page) {
        page.priceInput.shouldBe(visible);
    }

    public static void addButtonVisible(AdminPage page) {
        page.addButton.shouldBe(visible);
    }

    public static void productsTableVisible(AdminPage page) {
        page.productsTable.shouldBe(visible);
    }

    public static void backLinkVisible(AdminPage page) {
        page.backLink.shouldBe(visible);
    }

    public static void nameInputContainsText(AdminPage page, String name) {
        page.nameInput.shouldHave(value(name));
    }

    public static void priceInputContainsText(AdminPage page, String price) {
        page.priceInput.shouldHave(value(price));
    }

    public static void productRowVisible(AdminPage page, String name) {
        page.productRow(name).shouldBe(visible);
    }

    public static void updateButtonVisible(AdminPage page, String name) {
        page.updateButton(name).shouldBe(visible);
    }

    public static void toastVisible(AdminPage page, String message) {
        page.toasts.findBy(text(message)).shouldBe(visible);
    }

    public static void addToastVisible(AdminPage page) {
        toastVisible(page, "Товар успешно добавлен!");
    }

    public static void updateToastVisible(AdminPage page) {
        toastVisible(page, "обновлен");
    }
}
