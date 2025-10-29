package com.cognizant.Final_project;

import java.time.Duration;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class UsedCarsINBTest extends HackathonINBTest {
	//Used cars 

	@Test(priority = 3) 
    public void usedCarss() throws InterruptedException { 
     
        driver.navigate().to("https://www.zigwheels.com/");
        WebElement vehicle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()=\"MORE\"]")));
        act.moveToElement(vehicle).perform();
        
        List<WebElement> allVehicles = driver.findElements(By.xpath("//span[text()=\"MORE\"]/following-sibling::ul//li"));
        for (WebElement car : allVehicles) {
            if (car.getText().equalsIgnoreCase("used cars")) {
                car.click();
                break;
            }
        }
        
        List<WebElement> cities = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("#popularCityList>li>a")));
        for (WebElement city : cities) {
            if (city.getText().equalsIgnoreCase("chennai")) {
                city.click();
                break;
            }
        }
    }

    @Test(priority = 4, dependsOnMethods = "usedCarss")
    public void filteringCars() throws InterruptedException {
        System.out.println("--- Executing filteringCars ---");
        
        // Select Min Price
        WebElement minPrice = wait.until(ExpectedConditions.elementToBeClickable(By.id("priceFrom")));
        minPrice.click();
        Select selMin = new Select(minPrice); // Create new Select instance
        selMin.selectByIndex(1);

        // Select Max Price
        WebElement maxPrice = driver.findElement(By.id("priceTo"));
        maxPrice.click();
        Select selMax = new Select(maxPrice); // Create new Select instance
        selMax.selectByVisibleText("4 Lakh");
        maxPrice.click(); 

        WebElement popularModelsHeader = driver.findElement(By.xpath("//div[text()=\"Popular Models\"]"));
        js.executeScript("arguments[0].scrollIntoView()", popularModelsHeader);
        
        // Apply Popular Models filter
        List<WebElement> popularModels = driver.findElements(By.cssSelector(".usedCarMakeModelList >li>span>span>input "));
        for (WebElement pm : popularModels) {
            js.executeScript("arguments[0].scrollIntoView()", pm);
            js.executeScript("arguments[0].click()", pm);
            Thread.sleep(500); 
        }

        long lastHeight = (long) js.executeScript("return document.body.scrollHeight");
        while (true) {
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(1500); // Reduced sleep time
            long newHeight = (long) js.executeScript("return document.body.scrollHeight");
            if (newHeight == lastHeight) break;
            lastHeight = newHeight;
        }
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)"); // Scroll back up

        System.out.println("\nUsed Cars in Chennai filtered (Max 4 Lakh):");
        List<WebElement> allCars = driver.findElements(By.cssSelector(".pl-30.zw-sr-paddingLeft > a"));
        int count = 0;
        int fp = 0;

        for (WebElement ac : allCars) {
            String carPrices = ac.getAttribute("data-price");
           
      
                 int price = Integer.parseInt(carPrices);
                 if (price < 400000) {
                    count++;
                    System.out.println("Car Name: " + ac.getText());
                    System.out.println("Price: " + price);
                    System.out.println("---------------------------------------");
                 }
                 else if (price == 400000) {
                        fp++;
                   }
         }
        System.out.println("Total cars found after filter: " + allCars.size());
        System.out.println("Total cars  below 4 Lakhs: " + count);
        System.out.println("Cars with price exactly 4 Lakh: " + fp);
    }
}