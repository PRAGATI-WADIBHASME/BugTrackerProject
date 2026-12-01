package BugTracker.BugTracker;


import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Base64;
import java.util.Properties;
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

public class IssueCreatedwithmultiple_Image {
	WebDriver driver;
	Properties prop;
	FileInputStream fis;
	String title;
	String issueDescription;
	String FileName1;
	String FileName2;
	String formattedDescription1;
	String issueDescription2;
	String formattedDescription2;
	String issueDescription3;
	String formattedDescription3;
	String base64Image2;
	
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
    
//    @Test
    public void ReadpropetyFile() throws IOException {
      prop = new Properties();
        fis = new FileInputStream(
         "D:\\automation tetsing\\BugTracker\\NewData.properties"
        );

        prop.load(fis);

        title= prop.getProperty("Title");
       
        issueDescription =prop.getProperty("IssueDescription");
        FileName1=prop.getProperty("Screenshot_Name");
        FileName2=prop.getProperty("Screenshot_Name2");
        issueDescription2 =prop.getProperty("IssueDescription2");
        issueDescription3 =prop.getProperty("IssueDescription3");
        

        //for 1st Discription
        if (issueDescription.length() > 0) {
       	 if (issueDescription.contains("\\n")) {
            	formattedDescription1 =
                        issueDescription.replace("\\n", "<br>");
            } else {
            	formattedDescription1=issueDescription;
            }
       	
    	} else {
    		formattedDescription1="";
    	}
       
       
        // //for 2st Discription

        if (issueDescription2.length() > 0) {
        	 if (issueDescription2.contains("\\n")) {
             	formattedDescription2 ="<br>"+
                         issueDescription2.replace("\\n", "<br>");
             } else {
             	formattedDescription2="<br>"+issueDescription2;
             }
        	
     	} else {
     		formattedDescription2="";
     	}
        
        //for 3st Discription
        if (issueDescription3.length() > 0) {
       	 if (issueDescription3.contains("\\n")) {
            	formattedDescription3 =
                        issueDescription3.replace("\\n", "<br>");
            } else {
            	formattedDescription3=issueDescription3;
            }
       	
    	} else {
    		formattedDescription3="";
    	}
       
        
        
        
               
               
               fis.close();
               
    }

    @Test
    public void loginTest() throws InterruptedException, IOException {
    	ReadpropetyFile();
//    	Thread.sleep(10000);
//    	
    	driver.findElement(By.linkText("New Issue")).click();
    	
    	driver.findElement(By.xpath("//input[contains(@placeholder,'Enter an issue title')]"))
        .sendKeys(title);
    	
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
    	
    	Thread.sleep(1000);    	
    		
//    		 String description =
//                     "Menupoint:- Accounting - Transaction Rebook – Create New\r\n"
//                     + "The “Quantity” field should not accept negative values and should display 0 by default.\r\n"
//                     + "";
    	
//    	String description =
//    	        "Menupoint:- Accounting - Transaction Rebook – Create New<br>"
//    	      + "The “Quantity” field should not accept negative values and should display 0 by default.<br>"
//    	      + "Please verify the validation message.";
    	
    	
    	
    	
    
    	
    	String IssueClosing="Thanks & Regards,<br>"+"Rupali Patil";


                 // 3. Existing screenshot path
                 String screenshotPath = "C:\\Users\\pragati.wadibhasme\\Desktop\\issue folder\\"+FileName1+".png";
   
                 
                 // 4. Read existing screenshot
                 byte[] imageBytes =
                     Files.readAllBytes(Paths.get(screenshotPath));

                 // 5. Convert image into Base64
                 String base64Image =
                     Base64.getEncoder().encodeToString(imageBytes);
                 
                 /////
                 
              // 3. Existing screenshot path
                 
                 if (FileName2.length() > 0) {
                	  String screenshotPath2 = "C:\\Users\\pragati.wadibhasme\\Desktop\\issue folder\\"+FileName2+".png";
                      
                      // 4. Read existing screenshot
                      byte[] imageBytes2 =
                          Files.readAllBytes(Paths.get(screenshotPath2));

                      // 5. Convert image into Base64
                       base64Image2 =
                          Base64.getEncoder().encodeToString(imageBytes2);
                   	
                	} else {
                		base64Image2="";
                	}
                   
//                 String screenshotPath2 = "C:\\Users\\pragati.wadibhasme\\Desktop\\issue folder\\"+FileName2+".png";
//                 
//                 // 4. Read existing screenshot
//                 byte[] imageBytes2 =
//                     Files.readAllBytes(Paths.get(screenshotPath2));
//
//                 // 5. Convert image into Base64
//                 String base64Image2 =
//                     Base64.getEncoder().encodeToString(imageBytes2);

                 
                 ////
              
             	driver.switchTo().frame(
     		    driver.findElement(By.xpath(
     		        "//iframe[contains(@class,'cke_wysiwyg_frame')]"
     		    ))
     		);
                 
                 
                 
                 JavascriptExecutor js = (JavascriptExecutor) driver;
                 
                 
                 ////only desc
//                     		js.executeScript(
//                     		    "document.body.innerHTML = arguments[0];",
//                     		    "This is my issue description"
//                     		);
                     		
                     		
//                     		js.executeScript(
//                                    "document.body.innerHTML = " +
//                                    "arguments[0] + '<br><br>' + " +
//                                    "'<img src=\"data:image/png;base64,' + " +
//                                    "arguments[1] + '\" style=\"max-width:100%;height:auto;\" />';",
//                                    formattedDescription1,	
//                                    base64Image,IssueClosing
//                                );
//                     		
                     		

                 
                ////add image, desc and thank you message

                 
//                 js.executeScript(
//                		    "document.body.innerHTML = " +
//                		    "arguments[0] + '<br><br>' + " +
//                		    "'<img src=\"data:image/png;base64,' + " +
//                		    "arguments[1] + '\" style=\"max-width:100%;height:auto;\" />' + " +
//                		    "'<br><br>' + arguments[2] + " +
//                		    "'<br><br>' + arguments[3] + " +
//                		    " ''+ arguments[4] + " +
//                		    "'<img src=\"data:image/png;base64,' + " +
//                		    "arguments[5] + '\" style=\"max-width:100%;height:auto;\" />' + " +
//                		    "'<br><br>' + arguments[6];",
//                		    
//                		    formattedDescription1,
//                		    base64Image,
//                		    "TEST",
//                		    "Test11",
//                		    formattedDescription2,
//                		    base64Image2,
//                		    IssueClosing
//                		);		

               js.executeScript(
              		    "document.body.innerHTML = " +
              		    "arguments[0] + '<br><br>' + " +
              		    "'<img src=\"data:image/png;base64,' + " +
              		    "arguments[1] + '\" style=\"max-width:100%;height:auto;\" />' + " +
              		    " ''+ arguments[2] + " +
              		    "'<img src=\"data:image/png;base64,' + " +
              		    "arguments[3] + '\" style=\"max-width:100%;height:auto;\" />' + " +
              		    "'<br><br>' + arguments[4];",
              		    
              		    formattedDescription1,
              		    base64Image,
              		    formattedDescription2,
              		    base64Image2,
              		    IssueClosing
              		);	
                 
                 
                 
                
                     		
                
//                     		driver.switchTo().defaultContent();
    	
    	
    	
        
    }}

