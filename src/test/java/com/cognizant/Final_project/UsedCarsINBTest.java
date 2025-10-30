package com.cognizant.Final_project;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class UsedCarsINBTest extends HackathonINBTest {

   

    @Test(priority = 3)
    public void usedCarss() throws InterruptedException {
        driver.navigate().back();
        UsedCarsINBClass uci = new UsedCarsINBClass(driver);
        act.moveToElement(uci.vehicle).perform();
        for (WebElement uc : uci.ucSearch) {
            if (uc.getText().equalsIgnoreCase("used cars")) {
                uc.click();
                break;
            }
        }
        for (WebElement city : uci.allCities) {
            if (city.getText().equalsIgnoreCase("chennai")) {
                city.click();
                break;
            }
        }
    }

    @Test(priority = 4, dependsOnMethods = "usedCarss")
    public void filteringCars() throws InterruptedException {
    	 UsedCarsINBClass uci = new UsedCarsINBClass(driver);
//    	wait.until(ExpectedConditions.elementToBeClickable(uci.minPrice));
    	 Thread.sleep(4000);
        uci.minpINB();
        sel = new Select(uci.minPrice);
        sel.selectByIndex(1);
//        wait.until(ExpectedConditions.elementToBeClickable(uci.maxPrice));
        Thread.sleep(4000);
        uci.maxpINB();
        Select selMax = new Select(uci.maxPrice);
        selMax.selectByVisibleText("4 Lakh");
        uci.maxpINB();

        for (WebElement pm : uci.popularModels) {
        	js.executeScript("arguments[0].scrollIntoView()", pm);
            js.executeScript("arguments[0].click()", pm);
            Thread.sleep(1500);
        }

        long lastHeight = (long) js.executeScript("return document.body.scrollHeight");
        System.out.println("total height----------------"+lastHeight);
        while (true) {
            js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
            Thread.sleep(2500);
            long newHeight = (long) js.executeScript("return document.body.scrollHeight");
            System.out.println("after load-----------"+newHeight);
            if (newHeight == lastHeight) break;
            lastHeight = newHeight;
        }
        Thread.sleep(2000);
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
        Thread.sleep(1000);
        int count = 0;
        int fp = 0;
        for (WebElement ac : uci.allCars) {
            String carPrices = ac.getAttribute("data-price");
            // Remove commas and non-digit characters
            carPrices = carPrices.replaceAll("[^\\d]", "");
            int price = Integer.parseInt(carPrices);
            if (price < 400000) {
                    count++;
                    System.out.println("Car Name: " + ac.getText());
                    System.out.println("Price: " + price);
                    System.out.println("---------------------------------------");
                } else if (price == 400000) {
                    fp++;
                }
            
        }

        System.out.println("Total cars found after filter: " + uci.allCars.size());
        System.out.println("Total cars below 4 Lakhs: " + count);
        System.out.println("Cars with price exactly 4 Lakh: " + fp);
     
    }
}