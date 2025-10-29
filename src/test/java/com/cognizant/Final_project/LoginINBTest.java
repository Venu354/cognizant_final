package com.cognizant.Final_project;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.openqa.selenium.io.FileHandler;
public class LoginINBTest  extends HackathonINBTest{

	
	@Test(priority = 5) 
    public void LoginCheck() throws InterruptedException, IOException {
   
        while (!driver.getCurrentUrl().equals("https://www.zigwheels.com/")) {
            driver.navigate().back();
        }
        
        WebElement login = driver.findElement(By.id("forum_login_title_lg"));
        login.click();

        WebElement googleBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(),'Google')]")));
        googleBtn.click();
        
        String presentWindow = driver.getWindowHandle();
        Set<String> windowsHandles = driver.getWindowHandles();

        for (String windowHandle : windowsHandles) {
            if (!windowHandle.equals(presentWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
        
        WebElement emailBox = driver.findElement(By.id("identifierId"));
        emailBox.sendKeys("adgvyfjay@gmail.com");
        
        WebElement nextKey = driver.findElement(By.xpath("//*[@id=\"identifierNext\"]/div/button/span"));
        nextKey.click();
        
        Thread.sleep(2000); 

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destinationDir = new File(System.getProperty("user.dir") + "/INBscreenshots/ss.png");
        File destination = new File(destinationDir, "LoginErrorScreenshot.png");
        
        // Use Files.copy for reliable file operation
        src.renameTo(destination);
       
    }
}
