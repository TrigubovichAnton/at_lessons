package org.example.bug.bug.project.automation.exercise.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import lombok.Data;

import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;
@Data
public class ProductsPage {
    private final SelenideElement textAllProducts = $x("//*[@class='title text-center']");
    private final SelenideElement searchProductInput = $x("//*[@id='search_product']");
    private final SelenideElement buttonSearch = $x("//*[@id='submit_search']");
    private final SelenideElement textSearchedProducts = $x("//*[text()='Searched Products']");
    private final ElementsCollection searchedProducts = $$x("//div[@class='features_items']//*[@class='col-sm-4']");
    private final SelenideElement buttonViewProduct = $x("//*[@href='/product_details/1']");

}
