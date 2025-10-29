package com.cognizant.Final_project;
 
import java.awt.Desktop.Action;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.util.List;
import java.util.Set;


import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

	public class  HackathonINBTest {

	    
	    public  static WebDriver driver = null;
	    public static WebDriverWait wait;
	    public static JavascriptExecutor js;
	    public static Actions act;
	    public static Select sel;

	    @BeforeSuite // Use @BeforeSuite to open the browser only once for all tests
	    public void driverSetUp() throws InterruptedException {

	        driver = new EdgeDriver();
	        driver.get("https://www.zigwheels.com/");
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        
	        js = (JavascriptExecutor) driver;
	        act = new Actions(driver);
	        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    }

	    @AfterSuite // Use @AfterSuite to close the browser only once after all tests
	    public void tearDown() {
	            driver.quit();
	        }
}