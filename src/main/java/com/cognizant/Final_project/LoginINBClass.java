package com.cognizant.Final_project;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginINBClass {

    WebDriver driver;

    @FindBy(id = "forum_login_title_lg")
    public WebElement login;

    @FindBy(xpath = "//span[contains(text(),'Google')]")
    public WebElement googleBtn;

    @FindBy(id = "identifierId")
    public WebElement emailBox;

    @FindBy(xpath = "//*[@id='identifierNext']/div/button/span")
    public WebElement nextKey;

    public LoginINBClass(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void clickLogin() {
        login.click();
    }

    public void clickGoogleLogin() {
        googleBtn.click();
    }

    public void enterEmail(String mail) {
        emailBox.sendKeys(mail);
    }

    public void clickNext() {
        nextKey.click();
    }
}