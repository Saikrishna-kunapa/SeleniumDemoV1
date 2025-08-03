package co.testerClass;


import java.time.Duration;
import java.util.List;

import org.junit.jupiter.params.provider.Arguments;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.pageobject.MegentoWebApplication;

import io.github.bonigarcia.wdm.WebDriverManager;
import net.bytebuddy.asm.Advice.Argument;

public class SeleniumTest {
	
	WebDriver driver;
	MegentoWebApplication page;
	
	String URL = "https://magento.softwaretestingboard.com/";
	
	@BeforeTest
	public void setUp() {
		
		
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	
	@Test
	public void test1() throws Exception {
		
		driver.get(URL);
		
		page = new MegentoWebApplication(driver);
		
		page.moveTo(driver);
		
		
		driver.findElement(By.xpath("//input[@id=\"search\"]")).sendKeys("women tees", Keys.ENTER);
		
		List<WebElement> searchResult = driver.findElements(By.xpath("//dd[@class=\"item\"]"));
		
		int count =0;
		
		for (WebElement webElement : searchResult) {
			
		String teesCount = webElement.getText();
		System.out.println(teesCount);
			count++;
		}
		
		if(count == 5) {
			System.out.println("number of women tess are :" + count);
		}
		else {
			System.err.println("no tees found");
		}
		
		
		WebElement tee = driver.findElement(By.xpath(("//a[contains(text(),'Minerva ')]")));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
	
		
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
	
		
		js.executeScript("arguments[0].scrollIntoView()", tee);
		
		wait.until(ExpectedConditions.elementToBeClickable(tee));
		
				
		driver.findElement(By.xpath("//div[@aria-label ='M']")).click();
		
		driver.findElement(By.xpath("//div[@aria-label ='Blue']")).click();
		
		driver.findElement(By.xpath("//button[@id='product-addtocart-button']"));
		
		
		
		String actual = driver.findElement(By.xpath("//div[@class='content']/p")).getText();
		
		String expected = "This is a demo store to test your test automaiton scripts. No orders will be fulfilled. If you are facing any issue, email us at hello@softwaretestingboard.com.";
		
		
		Assert.assertEquals(actual, expected, "value not matched");
		
		
				
		
	}
	
	
	@AfterTest
	public void tearDown() {
		
		if(driver!=null) {
			driver.quit();
		}
	}
	
	

}
