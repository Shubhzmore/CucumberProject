package com.Flipkart.Stepdefination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class MobilePurchase {
	
	static WebDriver driver;
	
	@Given("User launch page")
	public void user_launch_page() {
		
		//System.setProperty("webdriver.edge.driver", "D:\\CGT\\JUNIT\\TestNG\\msedgedriver.exe");
		
				WebDriverManager.chromedriver().setup();
				
			 driver=new ChromeDriver();
				
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
				System.out.println("browser");
	  
	}

	@Given("User login Flipkart")
	public void user_login_flipkart() {
		
		System.out.println("Login");
		driver.get("https://www.flipkart.com/");
	   
	}

	@When("User Search Mobile")
	public void user_search_mobile() {
		
		WebElement search = driver.findElement(By.name("q"));
		search.sendKeys("Samsung S26",Keys.ENTER);
		System.out.println("Search");


	}

	@When("User Handle Window")
	public void user_handle_window() {
		
		System.out.println("Window");
		driver.getWindowHandle();
	
	}

	@Then("User Validate the product")
	public void user_validate_the_product() {
	
		System.out.println("Window");
	}


}
