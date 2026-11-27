package BugTracker.BugTracker;

import java.io.File;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Base64;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CreateIssue {
	WebDriver driver;
	
	 WebDriverWait wait = new WebDriverWait(
	            driver, Duration.ofSeconds(15));

    @BeforeMethod
    public void setup() throws FileNotFoundException {
    	
//   	 // Read data from text file
//        File file = new File("testData.txt");
//        Scanner sc = new Scanner(file);
//
//        String username = sc.nextLine();
//        String password = sc.nextLine();
//        

        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://bug.brain-behind.com/Projects/ProjectSummary/3009");
        
        driver.findElement(By.id("MainContent_LoginView_UserName")).sendKeys("rupali patil");

        driver.findElement(By.id("MainContent_LoginView_Password")).sendKeys("Rupali@123");
        
        driver.findElement(By.id("MainContent_LoginView_LoginButton")).click();
        
        
       
    }

    @Test
    public void loginTest() throws InterruptedException, IOException {
//    	Thread.sleep(10000);
//    	
    	driver.findElement(By.linkText("New Issue")).click();
    	
    	driver.findElement(By.xpath("//input[contains(@placeholder,'Enter an issue title')]"))
        .sendKeys("Issue for Transaction rebook Page");
    	
    	Select Status = new Select(driver.findElement(By.id("MainContent_DropStatus_dropStatus")));
    	Status.selectByVisibleText("New");
    	
    	
    	Select Priority = new Select(driver.findElement(By.id("MainContent_DropPriority_ddlPriority")));
    	Priority.selectByVisibleText("Low");
    	
    	Select Category = new Select(driver.findElement(By.id("MainContent_DropCategory_ddlComps")));
    	Category.selectByVisibleText("bug");
    	
    	
    	Select Owned_By = new Select(driver.findElement(By.id("MainContent_DropOwned_ddlUsers")));
    	Owned_By.selectByVisibleText("Rupali patil ");
    	
    	Select Assigned_To = new Select(driver.findElement(By.id("MainContent_DropAssignedTo_ddlUsers")));
    	Assigned_To.selectByVisibleText("Kushal Zope");
    	
    	
    	Select Type = new Select(driver.findElement(By.id("MainContent_DropIssueType_ddlType")));
    	Type.selectByVisibleText("Issue");
    	
    	
    	
    	driver.switchTo().frame(
    		    driver.findElement(By.xpath(
    		        "//iframe[contains(@class,'cke_wysiwyg_frame')]"
    		    ))
    		);

    		JavascriptExecutor js = (JavascriptExecutor) driver;

    		js.executeScript(
    		    "document.body.innerHTML = arguments[0];",
    		    "This is my issue description"
    		);

    	
    		driver.switchTo().defaultContent();
   
    	
    	
    	
    	
    	
    	
      

        
        
    	


        
    }}
