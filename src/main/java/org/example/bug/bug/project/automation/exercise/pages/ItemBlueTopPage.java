package org.example.bug.bug.project.automation.exercise.pages;

import com.codeborne.selenide.SelenideElement;
import org.example.bug.bug.project.automation.exercise.dto.ProductDTO;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class ItemBlueTopPage {
    private final SelenideElement name = $x("//*[text() = 'Blue Top']");
    private final SelenideElement category = $x("//*[contains(text(),'Category:')]");
    private final SelenideElement price = $x("//*[text() = 'Rs. 500']");
    private final SelenideElement availability = $x("//div[@class='product-information']//b[contains(text(), 'Availability:')]/..");
    private final SelenideElement condition = $x("//div[@class='product-information']//b[contains(text(), 'Condition:')]/..");
    private final SelenideElement brand = $x("//div[@class='product-information']//b[contains(text(), 'Brand:')]/..");

    public ProductDTO getActualBlueTopInfo() {
        return ProductDTO.builder()
                .name(name.shouldBe(visible).getText())
                .category(category.shouldBe(visible).getText())
                .price(price.shouldBe(visible).getText())
                .availability(availability.shouldBe(visible).getText())
                .condition(condition.shouldBe(visible).getText())
                .brand(brand.shouldBe(visible).getText())
                .build();
    }

}
