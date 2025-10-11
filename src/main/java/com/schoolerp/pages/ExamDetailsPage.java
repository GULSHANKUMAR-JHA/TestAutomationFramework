package com.schoolerp.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

//import com.schoolerp.utils.ConfigReader;

public class ExamDetailsPage {
	WebDriver driver;
	WebDriverWait wait;

	public ExamDetailsPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		WebElement examinationMenu = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[normalize-space()='Examination']")));
		examinationMenu.click();
	}

	public void navigationExamDetails() {
		WebElement cbseModule = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("exam.cbse.xpath"))));
		cbseModule.click();

		WebElement management = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@data-id='cbse-management']")));
		management.click();
		
//		WebElement setting = wait.until(
//				ExpectedConditions.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("exam.setting.xpath"))));
//		setting.click();
	}

	public void ExamSetUp() {
		WebElement setUp = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("exam.setup.xapath"))));
		setUp.click();
	}

	public void addNew() {
		WebElement addNew = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("exam.addnew.xpath"))));
		addNew.click();
	}

	public void enterExamName(String examName) {
		WebElement examNameField = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("exam.examname.xpath"))));
		examNameField.sendKeys(examName);
	}

	public void enterShortName(String shortName) {
		WebElement shortNameField = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("exam.shortname.xpath"))));
		shortNameField.sendKeys(shortName);
	}

	public void selectCategory(String category) {
		WebElement categoryDropDown = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("exam.category.xpath"))));
		Select catSelect = new Select(categoryDropDown);
		catSelect.selectByVisibleText(category);
	}

	public void selectClassName(String className) {
		try {
			// Step 1: Click the dropdown
			WebElement dropdown = wait.until(
					ExpectedConditions.elementToBeClickable(By.xpath(ConfigReader.getLocator("exam.classes.xpath"))));
			dropdown.click();

			Thread.sleep(1000); // optional pause for animation

			// Step 2: Build new correct XPath
			String optionXpath = "//div[@class='option-item' and normalize-space(text())='" + className + "']";

			WebElement classOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(optionXpath)));

			// Step 3: Scroll into view and click
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", classOption);
			classOption.click();
		} catch (Exception e) {
			System.out.println(" Unable to select class: " + className);
			e.printStackTrace();
		}
	}

	public void clickOnDash() {
		WebElement ClickOnDashboard = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("exam.clickOn.xpath"))));
		ClickOnDashboard.click();
	}

	public void enterStartDate(String startDate) {
		WebElement startDateField = wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("exam.startdate.xpath"))));
		startDateField.sendKeys(startDate);
	}

	public void enterEndtDate(String endDate) {
		WebElement endDateField = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("exam.enddate.xpath"))));
		endDateField.sendKeys(endDate);
	}

	public void clickSaveButton() {
		WebElement saveButton = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath(ConfigReader.getLocator("exam.savebutton.xpath"))));
		saveButton.click();
	}

	// Check for success message
	public boolean isSaveSuccessfull() {
		try {
			WebElement successMsg = wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("//div[contains(text(),'Examination added successfully.')]")));
			return successMsg.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// check for Error Message or any Server Error
	public boolean isErrorDisplayed() {
		try {
			WebElement errorMsg = wait
					.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"ncd91u4\"]")));
			return errorMsg.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

}
