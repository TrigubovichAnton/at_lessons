package org.example.bug.bug.project.automation.exercise.pages;

import com.codeborne.selenide.SelenideElement;
import org.example.bug.bug.project.automation.exercise.dto.ProductDTO;

import static com.codeborne.selenide.Selenide.$x;

public class ItemBlueTopPage {
    private final SelenideElement name = $x("//*[text() = 'Blue Top']");
    private final SelenideElement category = $x("//*[text() = 'Category: Women > Tops']");
    private final SelenideElement price = $x("//*[text() = 'Rs. 500']");
    private final SelenideElement availability = $x("//*[text() = 'Availability:']");
    private final SelenideElement condition = $x("//*[text() = 'Condition:']");
    private final SelenideElement brand = $x("//*[text() = 'Brand:']");

    public ProductDTO getActualBlueTopInfo() {
        return ProductDTO.builder()
                .name(name.getText())
                .category(category.getText())
                .price(price.getText())
                .availability(availability.getText())
                .condition(condition.getText())
                .brand(brand.getText())
                .build();
    }

}
