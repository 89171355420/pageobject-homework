package asserts;

import pages.MainPage;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.CollectionCondition.sizeGreaterThanOrEqual;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

public class MainPageAssert {

    public static void titleVisible(MainPage page) {
        page.title.shouldBe(visible);
    }

    public static void adminLinkVisible(MainPage page) {
        page.adminLink.shouldBe(visible);
    }

    public static void cartButtonVisible(MainPage page) {
        page.cartButton.shouldBe(visible);
    }

    public static void cartCountVisible(MainPage page) {
        page.cartCount.shouldBe(visible);
    }

    public static void productCardsVisible(MainPage page) {
        page.productCards.shouldHave(sizeGreaterThanOrEqual(1));
    }

    public static void productVisible(MainPage page, String name) {
        page.productCard(name).shouldBe(visible);
    }

    public static void productNameIs(MainPage page, String name) {
        page.productName(name).shouldHave(text(name));
    }

    public static void productPriceIs(MainPage page, String name, String price) {
        page.productPrice(name).shouldHave(text(price + " ₽"));
    }

    public static void quantityInputVisible(MainPage page, String name) {
        page.quantityInput(name).shouldBe(visible);
    }

    public static void quantityInputContains(MainPage page, String name, String qty) {
        page.quantityInput(name).shouldHave(value(qty));
    }

    public static void addToCartButtonVisible(MainPage page, String name) {
        page.addToCartButton(name).shouldBe(visible);
    }

    public static void cartCountIs(MainPage page, String count) {
        page.cartCount.shouldHave(text(count));
    }

    public static void toastVisible(MainPage page, String message) {
        page.toasts.findBy(text(message)).shouldBe(visible);
    }

    public static void orderAccepted(MainPage page) {
        toastVisible(page, "Заказ принят в обработку!");
    }

    public static void cartModalVisible(MainPage page) {
        page.cartModal.shouldBe(visible);
    }

    public static void cartItemsVisible(MainPage page) {
        page.cartItems.first().shouldBe(visible);
    }

    public static void itemsCountIs(MainPage page, int count) {
        page.cartItems.shouldHave(size(count));
    }

    public static void totalPriceVisible(MainPage page) {
        page.totalPrice.shouldBe(visible);
    }

    public static void makeOrderButtonVisible(MainPage page) {
        page.makeOrderButton.shouldBe(visible);
    }

    public static void closeCartButtonVisible(MainPage page) {
        page.closeCartButton.shouldBe(visible);
    }

    public static void totalPriceIs(MainPage page, int total) {
        page.totalPrice.shouldHave(text(String.valueOf(total)));
    }

    public static void itemVisible(MainPage page, String name) {
        page.item(name).shouldBe(visible);
    }

    public static void itemPriceIs(MainPage page, String name, int price) {
        page.itemPrice(name).shouldHave(text(price + " ₽"));
    }
}
