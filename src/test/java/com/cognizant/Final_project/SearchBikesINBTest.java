package com.cognizant.Final_project;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class SearchBikesINBTest extends HackathonINBTest {


    @Test(priority = 1)
    public void searchBikes() throws InterruptedException {
    	SearchBikesINBClass sbi = new SearchBikesINBClass(driver);
        act.moveToElement(sbi.newBikes).perform();
        Thread.sleep(2000);
        for (WebElement txt : sbi.allBikes) {
            if (txt.getText().equalsIgnoreCase("Upcoming Bikes")) {
                txt.click();
                break;
            }
        }
 }

    @Test(priority = 2, dependsOnMethods = "searchBikes")
    public void hondaBikes() {
    	SearchBikesINBClass sbi = new SearchBikesINBClass(driver);
        js.executeScript("arguments[0].scrollIntoView()", sbi.ScrollHonda);
        js.executeScript("arguments[0].click()", sbi.hondaLink);

        for (WebElement cp : sbi.checkPrices) {
            String price = cp.getAttribute("data-price");
            if (Integer.parseInt(price) < 400000) {
                System.out.println("Bike Model Name : " + cp.findElement(By.cssSelector(".lnk-hvr")).getText());
                System.out.println("Bike price : " + cp.findElement(By.cssSelector(".b.fnt-15")).getText());
                System.out.println("Expected launch date : " + cp.findElement(By.cssSelector(".clr-try.fnt-14")).getText());
            }
        }
	}
}