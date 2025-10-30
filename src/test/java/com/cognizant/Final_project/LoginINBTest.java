package com.cognizant.Final_project;

import java.io.File;
import java.io.IOException;
import java.util.Set;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class LoginINBTest extends HackathonINBTest {

    @Test(priority = 5)
    public void LoginCheck() throws InterruptedException, IOException {

        LoginINBClass lic = new LoginINBClass(driver);

        while (!driver.getCurrentUrl().equals("https://www.zigwheels.com/")) {
            driver.navigate().back();
        }

        lic.clickLogin();

        wait.until(ExpectedConditions.elementToBeClickable(lic.googleBtn)).click();

        String presentWindow = driver.getWindowHandle();
        Set<String> windowsHandles = driver.getWindowHandles();

        for (String windowHandle : windowsHandles) {
            if (!windowHandle.equals(presentWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }

        lic.enterEmail("adgvyfjay@gmail.com");
        lic.clickNext();
        Thread.sleep(3000);

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destinationDir = new File(System.getProperty("user.dir") + "/INBscreenshots/new.png");

        src.renameTo(destinationDir);
    }
}