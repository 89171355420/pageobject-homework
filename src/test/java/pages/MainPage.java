package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class MainPage {

    public final SelenideElement title = $("#main-title");
    public final SelenideElement adminLink = $("a[href='/admin']");
    public final SelenideElement cartButton = $("#open-cart-btn");
    public final SelenideElement cartCount = $("#cart-count");
    public final ElementsCollection productCards = $$(".product-card");
    public final ElementsCollection toasts = $$(".toast");
    public final SelenideElement cartModal = $("#cartModal");
    public final ElementsCollection cartItems = $$("#cart-items .cart-item");
    public final SelenideElement totalPrice = $("#total-price");
    public final SelenideElement makeOrderButton = $("#makeOrder");
    public final SelenideElement closeCartButton = $("#close-modal");

    public void open() {
        Selenide.open("/");
    }

    public String getTitle() {
        return title.getText();
    }

    public void clickAdminLink() {
        adminLink.click();
    }

    public void clickCartButton() {
        cartButton.click();
    }

    public String getCartCount() {
        return cartCount.getText();
    }

    // ищем карточку по названию
    public SelenideElement productCard(String name) {
        return productCards.findBy(text(name));
    }

    public SelenideElement productName(String name) {
        return productCard(name).$("h4");
    }

    public SelenideElement productPrice(String name) {
        return productCard(name).$("div");
    }

    public SelenideElement quantityInput(String name) {
        return productCard(name).find("input.qty-input");
    }

    public SelenideElement addToCartButton(String name) {
        return productCard(name).find("button[data-action='add-to-cart']");
    }

    public String getProductPrice(String name) {
        return productPrice(name).getText();
    }

    public void setQuantity(String name, String qty) {
        quantityInput(name).clear();
        quantityInput(name).sendKeys(qty);
    }

    public void clickAddToCart(String name) {
        addToCartButton(name).click();
    }

    public String getToastText() {
        return toasts.last().getText();
    }

    public void clickMakeOrder() {
        makeOrderButton.click();
    }

    public void closeCart() {
        closeCartButton.click();
    }

    public String getTotalPrice() {
        return totalPrice.getText();
    }

    public SelenideElement item(String name) {
        return cartItems.findBy(text(name));
    }

    // цена товара в карзине
    public SelenideElement itemPrice(String name) {
        return item(name).$("div:nth-child(3)");
    }

    public String getItemPrice(String name) {
        return itemPrice(name).getText();
    }
}
