package tests;

import asserts.AdminPageAssert;
import asserts.LoginPageAssert;
import asserts.MainPageAssert;
import com.codeborne.selenide.Configuration;
import config.Config;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.AdminPage;
import pages.LoginPage;
import pages.MainPage;

import java.util.List;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static io.restassured.RestAssured.given;

class PageObjectTests {

    private MainPage mainPage;
    private LoginPage loginPage;
    private AdminPage adminPage;

    @BeforeAll
    static void printConfig() {
        Config.print();
    }

    @BeforeEach
    void setUp() {
        Configuration.browser = "chrome";
        Configuration.baseUrl = Config.UI_URL;
        Configuration.browserSize = "1440x900";
        Configuration.timeout = Config.ELEMENT_TIMEOUT;
        deleteAllProducts();
        mainPage = new MainPage();
        loginPage = new LoginPage();
        adminPage = new AdminPage();
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    void addThreeProductsAndPay() {
        // кладем 3 штуки и оплачиваем
        loginAsAdmin();
        addProduct(Config.PRODUCT_NAME, Config.PRODUCT_PRICE);

        mainPage.open();
        MainPageAssert.titleVisible(mainPage);
        MainPageAssert.adminLinkVisible(mainPage);
        MainPageAssert.cartButtonVisible(mainPage);
        MainPageAssert.cartCountVisible(mainPage);
        MainPageAssert.productCardsVisible(mainPage);
        MainPageAssert.productVisible(mainPage, Config.PRODUCT_NAME);
        MainPageAssert.productNameIs(mainPage, Config.PRODUCT_NAME);
        MainPageAssert.productPriceIs(mainPage, Config.PRODUCT_NAME, Config.PRODUCT_PRICE);
        MainPageAssert.quantityInputVisible(mainPage, Config.PRODUCT_NAME);
        MainPageAssert.addToCartButtonVisible(mainPage, Config.PRODUCT_NAME);

        mainPage.setQuantity(Config.PRODUCT_NAME, "3");
        MainPageAssert.quantityInputContains(mainPage, Config.PRODUCT_NAME, "3");
        mainPage.clickAddToCart(Config.PRODUCT_NAME);
        MainPageAssert.cartCountIs(mainPage, "3");

        mainPage.clickCartButton();
        MainPageAssert.cartModalVisible(mainPage);
        MainPageAssert.itemsCountIs(mainPage, 1);
        MainPageAssert.totalPriceIs(mainPage, 300);

        mainPage.clickMakeOrder();
        MainPageAssert.orderAccepted(mainPage);
    }

    @Test
    void totalPriceInCartIsCorrect() {
        // 3 разных товара, проверяем сумму в корзине
        loginAsAdmin();
        addProduct("Хлеб", "40");
        addProduct("Молоко", "60");
        addProduct("Сыр", "100");

        mainPage.open();
        MainPageAssert.productVisible(mainPage, "Хлеб");
        MainPageAssert.productVisible(mainPage, "Молоко");
        MainPageAssert.productVisible(mainPage, "Сыр");

        mainPage.setQuantity("Хлеб", "2");
        mainPage.clickAddToCart("Хлеб");
        mainPage.setQuantity("Молоко", "1");
        mainPage.clickAddToCart("Молоко");
        mainPage.setQuantity("Сыр", "1");
        mainPage.clickAddToCart("Сыр");

        mainPage.clickCartButton();
        MainPageAssert.cartModalVisible(mainPage);
        MainPageAssert.cartItemsVisible(mainPage);
        MainPageAssert.itemsCountIs(mainPage, 3);
        MainPageAssert.totalPriceVisible(mainPage);
        MainPageAssert.makeOrderButtonVisible(mainPage);
        MainPageAssert.closeCartButtonVisible(mainPage);
        MainPageAssert.itemPriceIs(mainPage, "Хлеб", 40 * 2);
        MainPageAssert.itemPriceIs(mainPage, "Молоко", 60);
        MainPageAssert.itemPriceIs(mainPage, "Сыр", 100);
        MainPageAssert.totalPriceIs(mainPage, 40 * 2 + 60 + 100);
    }

    @Test
    void addProductInAdmin() {
        // заходим в админку и создаем товар
        loginPage.open();
        LoginPageAssert.loginFieldVisible(loginPage);
        LoginPageAssert.passwordFieldVisible(loginPage);
        LoginPageAssert.loginButtonVisible(loginPage);

        loginPage.typeLogin(Config.ADMIN_LOGIN);
        LoginPageAssert.loginFieldContainsText(loginPage, Config.ADMIN_LOGIN);
        loginPage.typePassword(Config.ADMIN_PASSWORD);
        LoginPageAssert.passwordFieldContainsText(loginPage, Config.ADMIN_PASSWORD);
        loginPage.clickLoginButton();

        AdminPageAssert.nameInputVisible(adminPage);
        AdminPageAssert.priceInputVisible(adminPage);
        AdminPageAssert.addButtonVisible(adminPage);
        AdminPageAssert.backLinkVisible(adminPage);

        adminPage.typeName(Config.PRODUCT_NAME);
        AdminPageAssert.nameInputContainsText(adminPage, Config.PRODUCT_NAME);
        adminPage.typePrice(Config.PRODUCT_PRICE);
        AdminPageAssert.priceInputContainsText(adminPage, Config.PRODUCT_PRICE);
        adminPage.clickAdd();
        AdminPageAssert.addToastVisible(adminPage);
        AdminPageAssert.productsTableVisible(adminPage);
    }

    @Test
    void editProductInAdmin() {
        // правим товар в админке, потом смотрим на главной
        loginAsAdmin();
        addProduct(Config.PRODUCT_NAME, Config.PRODUCT_PRICE);

        AdminPageAssert.updateButtonVisible(adminPage, Config.PRODUCT_NAME);
        adminPage.editProduct(Config.PRODUCT_NAME, "Товар изменен", "250");
        AdminPageAssert.updateToastVisible(adminPage);

        adminPage.clickBackLink();
        MainPageAssert.productVisible(mainPage, "Товар изменен");
        MainPageAssert.productPriceIs(mainPage, "Товар изменен", "250");
    }

    private void loginAsAdmin() {
        loginPage.open();
        loginPage.typeLogin(Config.ADMIN_LOGIN);
        loginPage.typePassword(Config.ADMIN_PASSWORD);
        loginPage.clickLoginButton();
        AdminPageAssert.nameInputVisible(adminPage);
    }

    private void addProduct(String name, String price) {
        adminPage.typeName(name);
        adminPage.typePrice(price);
        adminPage.clickAdd();
        AdminPageAssert.productRowVisible(adminPage, name);
    }

    // чистим товары через апи перед каждым тестом
    private void deleteAllProducts() {
        List<Integer> ids = given()
                .baseUri(Config.API_URL)
                .auth().basic(Config.ADMIN_LOGIN, Config.ADMIN_PASSWORD)
                .get("/goods/list?page=0&size=100")
                .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getList("goods.id", Integer.class);

        for (Integer id : ids) {
            given()
                    .baseUri(Config.API_URL)
                    .auth().basic(Config.ADMIN_LOGIN, Config.ADMIN_PASSWORD)
                    .delete("/goods/" + id)
                    .then()
                    .statusCode(200);
        }
    }
}
