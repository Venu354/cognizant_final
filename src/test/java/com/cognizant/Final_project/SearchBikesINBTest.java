package com.cognizant.Final_project;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class SearchBikesINBTest extends HackathonINBTest {
	
	@Test(priority = 1)
    public void searchBikes() {
        WebElement newBikes = driver.findElement(By.xpath("//span[text()=\"NEW BIKES\"]"));
        act.moveToElement(newBikes).perform();
   
        List<WebElement> allBikes = driver.findElements(By.xpath("//span[text()=\"NEW BIKES\"]/following-sibling::ul//li"));
        for (WebElement txt : allBikes) {
            if (txt.getText().equals("Upcoming Bikes")) {
                txt.click();
                break;
            }
        }
    }
	
	

    @Test(priority = 2, dependsOnMethods = "searchBikes")
    public void hondaBikes() {
   
        WebElement ScrollHonda = driver.findElement(By.xpath("//a[text()='Honda']"));
        js.executeScript("arguments[0].scrollIntoView()", ScrollHonda);
        WebElement hondaLink = driver.findElement(By.xpath("//a[text()='Honda']"));
        js.executeScript("arguments[0].click()", hondaLink);
        js.executeScript("window.scrollBy(0, 300)");

        List<WebElement> checkPrices = driver.findElements(By.cssSelector(".col-lg-4.txt-c.rel.modelItem "));
        System.out.println("\nUpcoming Honda Bikes below 4 Lakhs:");
        for (WebElement cp : checkPrices) {
            String price = cp.getAttribute("data-price");
            
            if (price != null && !price.isEmpty()) {
                try {
                    if (Integer.parseInt(price) < 400000) {
                        System.out.println("Bike Model Name : " + cp.findElement(By.cssSelector(".lnk-hvr ")).getText());
                        System.out.println("Bike price : " + cp.findElement(By.cssSelector(".b.fnt-15")).getText());
                        System.out.println("Expected launch date : " + cp.findElement(By.cssSelector(".clr-try.fnt-14")).getText());
                        System.out.println("---------------------------------------");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Warning: Could not parse price for a bike.");
                }
            }
            
        }
    }
}