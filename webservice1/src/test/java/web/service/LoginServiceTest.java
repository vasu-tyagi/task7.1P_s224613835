package web.service;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {
	
	private void sleep(long sec) {
		try {
			Thread.sleep(sec*1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	private void setupDriver() {
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver/chromedriver.exe");
	}
	
	private String getLoginUrl() {
		return "file:///C:/Users/User/Documents/task7_1P/pages/login.html";
	}

	@Test
	public void testLoginSuccessStudentId() {
		setupDriver();
		WebDriver driver = new ChromeDriver();		
		driver.navigate().to(getLoginUrl());
		sleep(2);
		
		driver.findElement(By.id("username")).sendKeys("s224613835");
		driver.findElement(By.id("passwd")).sendKeys("vasu_pass");
		driver.findElement(By.id("dob")).sendKeys("13-06-2003");
		
		driver.findElement(By.cssSelector("[type=submit]")).submit();
		sleep(2);
		
		Assert.assertEquals("success", driver.getTitle());
		Assert.assertTrue(driver.findElement(By.id("loginStatus")).getText().contains("success"));
		Assert.assertEquals("success", driver.findElement(By.id("loginStatus")).getAttribute("class"));
		driver.close();
	}

	@Test
	public void testLoginSuccessVasu() {
		setupDriver();
		WebDriver driver = new ChromeDriver();		
		driver.navigate().to(getLoginUrl());
		sleep(2);
		
		driver.findElement(By.id("username")).sendKeys("vasu");
		driver.findElement(By.id("passwd")).sendKeys("vasu_pass");
		driver.findElement(By.id("dob")).sendKeys("13-06-2003");
		
		driver.findElement(By.cssSelector("[type=submit]")).submit();
		sleep(2);
		
		Assert.assertEquals("success", driver.getTitle());
		Assert.assertTrue(driver.findElement(By.id("loginStatus")).getText().contains("success"));
		Assert.assertEquals("success", driver.findElement(By.id("loginStatus")).getAttribute("class"));
		driver.close();
	}

	@Test
	public void testLoginSuccessAhsan() {
		setupDriver();
		WebDriver driver = new ChromeDriver();		
		driver.navigate().to(getLoginUrl());
		sleep(2);
		
		driver.findElement(By.id("username")).sendKeys("ahsan");
		driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");
		driver.findElement(By.id("dob")).sendKeys("01-01-1990");
		
		driver.findElement(By.cssSelector("[type=submit]")).submit();
		sleep(2);
		
		Assert.assertEquals("success", driver.getTitle());
		Assert.assertTrue(driver.findElement(By.id("loginStatus")).getText().contains("success"));
		Assert.assertEquals("success", driver.findElement(By.id("loginStatus")).getAttribute("class"));
		driver.close();
	}

	@Test
	public void testLoginSuccessTestUser() {
		setupDriver();
		WebDriver driver = new ChromeDriver();		
		driver.navigate().to(getLoginUrl());
		sleep(2);
		
		driver.findElement(By.id("username")).sendKeys("testuser");
		driver.findElement(By.id("passwd")).sendKeys("test_pass");
		driver.findElement(By.id("dob")).sendKeys("31-12-2000");
		
		driver.findElement(By.cssSelector("[type=submit]")).submit();
		sleep(2);
		
		Assert.assertEquals("success", driver.getTitle());
		Assert.assertTrue(driver.findElement(By.id("loginStatus")).getText().contains("success"));
		Assert.assertEquals("success", driver.findElement(By.id("loginStatus")).getAttribute("class"));
		driver.close();
	}

	@Test
	public void testLoginFailureWrongUsername() {
		setupDriver();
		WebDriver driver = new ChromeDriver();		
		driver.navigate().to(getLoginUrl());
		sleep(2);
		
		driver.findElement(By.id("username")).sendKeys("wrong");
		driver.findElement(By.id("passwd")).sendKeys("vasu_pass");
		driver.findElement(By.id("dob")).sendKeys("13-06-2003");
		
		driver.findElement(By.cssSelector("[type=submit]")).submit();
		sleep(2);
		
		Assert.assertEquals("fail", driver.getTitle());
		Assert.assertTrue(driver.findElement(By.id("loginStatus")).getText().contains("fail"));
		Assert.assertEquals("fail", driver.findElement(By.id("loginStatus")).getAttribute("class"));
		driver.close();
	}

	@Test
	public void testLoginFailureWrongPassword() {
		setupDriver();
		WebDriver driver = new ChromeDriver();		
		driver.navigate().to(getLoginUrl());
		sleep(2);
		
		driver.findElement(By.id("username")).sendKeys("vasu");
		driver.findElement(By.id("passwd")).sendKeys("wrong_pass");
		driver.findElement(By.id("dob")).sendKeys("13-06-2003");
		
		driver.findElement(By.cssSelector("[type=submit]")).submit();
		sleep(2);
		
		Assert.assertEquals("fail", driver.getTitle());
		Assert.assertTrue(driver.findElement(By.id("loginStatus")).getText().contains("fail"));
		Assert.assertEquals("fail", driver.findElement(By.id("loginStatus")).getAttribute("class"));
		driver.close();
	}

	@Test
	public void testLoginFailureWrongDob() {
		setupDriver();
		WebDriver driver = new ChromeDriver();		
		driver.navigate().to(getLoginUrl());
		sleep(2);
		
		driver.findElement(By.id("username")).sendKeys("vasu");
		driver.findElement(By.id("passwd")).sendKeys("vasu_pass");
		driver.findElement(By.id("dob")).sendKeys("01-01-1980");
		
		driver.findElement(By.cssSelector("[type=submit]")).submit();
		sleep(2);
		
		Assert.assertEquals("fail", driver.getTitle());
		Assert.assertTrue(driver.findElement(By.id("loginStatus")).getText().contains("fail"));
		Assert.assertEquals("fail", driver.findElement(By.id("loginStatus")).getAttribute("class"));
		driver.close();
	}
	
	@Test
	public void testLoginFailureEmptyFields() {
		setupDriver();
		WebDriver driver = new ChromeDriver();		
		driver.navigate().to(getLoginUrl());
		sleep(2);
		
		// Submitting empty form
		driver.findElement(By.cssSelector("[type=submit]")).submit();
		sleep(2);
		
		Assert.assertEquals("fail", driver.getTitle());
		Assert.assertTrue(driver.findElement(By.id("loginStatus")).getText().contains("fail"));
		Assert.assertEquals("fail", driver.findElement(By.id("loginStatus")).getAttribute("class"));
		driver.close();
	}
}
