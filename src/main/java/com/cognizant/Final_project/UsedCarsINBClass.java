package com.cognizant.Final_project;

import java.util.List;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UsedCarsINBClass {

    WebDriver driver;

    @FindBy(xpath = "//span[text()='MORE']")
    public WebElement vehicle;

    @FindBy(xpath = "//span[text()='MORE']/following-sibling::ul//li")
    public List<WebElement> ucSearch;

    @FindBy(css = "#popularCityList>li>a")
    List<WebElement> allCities;

    @FindBy(id = "priceFrom")
    public WebElement minPrice;

    @FindBy(id = "priceTo")
    public WebElement maxPrice;

    @FindBy(xpath = "//div[text()='Popular Models']")
    public WebElement popularModelsHeader;

    @FindBy(css = ".usedCarMakeModelList >li>span>span>input")
    public List<WebElement> popularModels;

    @FindBy(css = ".pl-30.zw-sr-paddingLeft > a")
    public List<WebElement> allCars;

    public void maxpINB() {
        maxPrice.click();
    }
    
    public void minpINB() {
    	minPrice.click();
    }

    public UsedCarsINBClass(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
}