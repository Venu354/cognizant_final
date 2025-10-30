package com.cognizant.Final_project;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SearchBikesINBClass {

    WebDriver driver;

    @FindBy(xpath = "//span[text()='NEW BIKES']")
    WebElement newBikes;

    @FindBy(xpath = "//span[text()='NEW BIKES']/following-sibling::ul//li/a")
    List<WebElement> allBikes;

    @FindBy(xpath = "//a[text()='Honda']")
    WebElement ScrollHonda;

    @FindBy(xpath = "//a[text()='Honda']")
    WebElement hondaLink;

    @FindBy(css = ".col-lg-4.txt-c.rel.modelItem")
    List<WebElement> checkPrices;

    public SearchBikesINBClass(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
}