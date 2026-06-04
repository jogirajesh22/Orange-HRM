package Assigment1;

import java.awt.AWTException;
import java.awt.Desktop.Action;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class robots {

	public static void main(String[] args) throws InterruptedException, AWTException {
		System.setProperty("Webdriver.Chrome.driver", " C:\\Users\\R.C.SEKHAR\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new  ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
		
		driver.findElement(By.xpath("//input[@name='txtUserName']")).sendKeys("selenium");
		driver.findElement(By.xpath("//input[@name='txtPassword']")).sendKeys("rajeshjogi");
		driver.findElement(By.xpath("//input[@type='Submit']")).click();
		
		Thread.sleep(2000);
		
		Actions A = new Actions(driver);
		
		A.moveToElement(driver.findElement(By.xpath("//span[@class='drop current']"))).perform();
		
		driver.findElement(By.xpath("//span[text()='Add Employee']")).click();
		
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@name='rightMenu']")));
		
		driver.findElement(By.xpath("//input[@name='txtEmployeeId']")).clear();
		
		driver.findElement(By.xpath("//input[@name='txtEmployeeId']")).sendKeys("11");
		
		driver.findElement(By.xpath("//input[@name='txtEmpLastName']")).sendKeys("siva");		
		
		driver.findElement(By.xpath("//input[@name='txtEmpFirstName']")).sendKeys("sriram");
		
		driver.findElement(By.xpath("//input[@name='txtEmpMiddleName']")).sendKeys("rajesh");
		
		driver.findElement(By.xpath("//input[@name='txtEmpNickName']")).sendKeys("last");
		
		
		Thread.sleep(2000);
		
		A.moveToElement(driver.findElement(By.xpath("//input[@name='photofile']"))).click().perform();
		
		 Thread.sleep(2000);
		 
		 StringSelection ss = new StringSelection("C:\\Users\\R.C.SEKHAR\\Pictures\\wallpapersden.com_lion-from-the-lion-king_1920x1080 (1).jpg");
		 Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss,null);
		 
		 Thread.sleep(2000);
		 
		 Robot R = new Robot();
		 
		 R.keyPress(KeyEvent.VK_CONTROL);
         R.keyPress(KeyEvent.VK_V);
         R.keyRelease(KeyEvent.VK_CONTROL);
         R.keyRelease(KeyEvent.VK_V);
         
         Thread.sleep(2000);
         
         R.keyPress(KeyEvent.VK_ENTER);
         R.keyRelease(KeyEvent.VK_ENTER);
         
         Thread.sleep(2000);
         driver.findElement(By.xpath("//input[@id='btnEdit']")).click();
         
        
        

		 
	}

}
