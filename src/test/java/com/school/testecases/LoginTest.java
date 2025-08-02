package com.school.testecases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.schoolerp.base.BaseTest;
import com.schoolerp.pages.ConfigReader;
import com.schoolerp.utils.ExcelUtil;

public class LoginTest extends BaseTest {
	@Test(dataProviderClass = ExcelUtil.class, dataProvider = "stadata")
	public void ValidLoginTest(String username, String password) {

	    driver.findElement(By.xpath(ConfigReader.getLocator("login.username.xpath"))).sendKeys(username);
	    driver.findElement(By.xpath(ConfigReader.getLocator("login.password.xpath"))).sendKeys(password);
	    driver.findElement(By.xpath(ConfigReader.getLocator("login.submitbutton.xpath"))).click();
	    

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    WebElement dashboard = wait
	            .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='navbar-header']")));
	    Assert.assertTrue(dashboard.isDisplayed(), "Login failed: Dashboard is not displayed");
	    
	}
}

