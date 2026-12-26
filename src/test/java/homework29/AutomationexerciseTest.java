package homework29;

import org.example.bug.bug.project.automation.exercise.dto.ProductDTO;
import org.example.bug.bug.project.automation.exercise.pages.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.attributeMatching;
import static com.codeborne.selenide.Condition.visible;

public class AutomationexerciseTest {
    HomePage homePage;
    LoginPage loginPage;
    CreateAccountPage createAccountPage;
    CreatedAccountPage createdAccountPage;
    DeletedAccount deletedAccount;
    ProductsPage productsPage;
ItemBlueTopPage itemBlueTopPage;
    @BeforeMethod
    public void init() {
        homePage = new HomePage();
        loginPage = new LoginPage();
        createAccountPage = new CreateAccountPage();
        createdAccountPage = new CreatedAccountPage();
        deletedAccount = new DeletedAccount();
        productsPage = new ProductsPage();
        itemBlueTopPage = new ItemBlueTopPage();
    }

    @Test(testName = "Test Case 1: Register User")
    public void testCase1() {
        homePage.openWebsite();
        homePage.getButtonHome()
                .shouldBe(visible)
                .shouldHave(attributeMatching("style", ".*orange.*"));
        homePage.clickLogin();
        loginPage.getTextNewUserSignup().shouldBe(visible);
        loginPage.newUserSignUp("petr", "petrovich@petr");
        createAccountPage.getEnterAccountInformation().shouldBe(visible);
        createAccountPage.fillAccountInformation();
        createAccountPage.fillAdressInformation();
        createdAccountPage.getAccountCreatedMessage().shouldBe(visible);
        createdAccountPage.getButtonContinue().click();
        homePage.getLoggedInAsName().shouldBe(visible);
        homePage.getButtonDeleteAccount().click();
        deletedAccount.getAccountDeleteddMessage().shouldBe(visible);
        deletedAccount.getButtonContinue().click();
    }

    @Test(testName = "Test Case 9: Search Product")
    public void testCase9() {
        homePage.openWebsite();
        homePage.getButtonHome()
                .shouldBe(visible)
                .shouldHave(attributeMatching("style", ".*orange.*"));
        homePage.getButtonProducts().click();
        productsPage.getTextAllProducts().shouldBe(visible);
        createAccountPage.sendText(productsPage.getSearchProductInput(), "men");
        productsPage.getButtonSearch().click();
        productsPage.getTextSearchedProducts().shouldBe(visible);
        productsPage.getSearchedProducts().shouldHave(size(4));
        for (int i = 0; i < productsPage.getSearchedProducts().size(); i++) {
            productsPage.getSearchedProducts().get(i).shouldBe(visible);
        }
    }
    @Test (testName = "Test Case 8: Verify All Products and product detail page")
    public void testCase8 () {
        homePage.openWebsite();
        homePage.getButtonProducts().click();
        productsPage.getTextAllProducts().shouldBe(visible);
        for (int i = 0; i < productsPage.getSearchedProducts().size(); i++) {
            productsPage.getSearchedProducts().get(i).shouldBe(visible);
        }
        productsPage.getButtonViewProduct().click();
        ProductDTO expectedBlueTopInfo = ProductDTO.builder()
                .name("Blue Top")
                .category("Category: Women > Tops")
                .price("Rs. 500")
                .availability("Availability: In StockIn Stock Products")
                .condition("Condition: New")
                .brand("Brand: Polo")
                .build();

        ProductDTO actualBlueTopInfo = itemBlueTopPage.getActualBlueTopInfo();
        Assert.assertEquals(actualBlueTopInfo,expectedBlueTopInfo,"Несовпадение информации");
    }
}
