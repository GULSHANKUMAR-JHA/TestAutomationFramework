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
import com.schoolerp.pages.ExamDetailsPage;
import com.schoolerp.pages.ExamWeightage;

public class ExamWeightageTest extends BaseTest {

	
	// Positive test case: creates exam weightage using data from Excel.
	
	@Test(dataProvider = "stadata", dataProviderClass = com.schoolerp.utils.ExcelUtil.class)
	public void createExamWeightage(String className, String TermName, String ExamName, String weightage) {
		loginAndNavigate();

		ExamWeightage ew = new ExamWeightage(driver);
		ew.setUpExamWeightage();
		ew.addNew();
		ew.selectClassName(className);
		ew.SelectTermName(TermName);
		ew.SelectExamName(ExamName);
		ew.addWeightage(weightage);

		System.out.println("Selected class: " + className);
		System.out.println("Selected Term: " + TermName);
		System.out.println("Selected Exam: " + ExamName);
		System.out.println("Entered weightage: " + weightage);

		ew.clickSaveButton();

		String errorText = ew.getErrorMessage();
		if (errorText != null) {
			System.out.println("Error occurred while saving the exam: " + errorText);
			Assert.fail("Exam not saved due to error: " + errorText);
		} else if (ew.isSaveSuccessfull()) {
			System.out.println("Exam saved successfully.");
		} else {
			System.out.println("Neither success nor known error appeared.");
			Assert.fail("Unknown issue occurred.");
		}
	}
                // Negative Test Case missing Weightage 
	@Test
	public void createExamWeightageMissingWeightage() {
		loginAndNavigate();

		ExamWeightage ew = new ExamWeightage(driver);
		ew.setUpExamWeightage();
		ew.addNew();
		ew.selectClassName("VI");
		ew.SelectTermName("TERM-1");
		ew.SelectExamName("PERIODIC TEST");

		ew.clickSaveButton();

		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement validationMsg = wait.until(
					ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[text()='Weightage is required.']")));

			Assert.assertTrue(validationMsg.isDisplayed(), "Validation error is not displayed.");
			System.out.println("Validation message shown: " + validationMsg.getText());
		} catch (Exception e) {
			Assert.fail("Expected validation message 'Weightage is required.' not found.");
		}
	}

	private void loginAndNavigate() {
		driver.findElement(By.xpath(ConfigReader.getLocator("login.username.xpath")))
				.sendKeys(ConfigReader.get("username"));
		driver.findElement(By.xpath(ConfigReader.getLocator("login.password.xpath")))
				.sendKeys(ConfigReader.get("password"));
		driver.findElement(By.xpath(ConfigReader.getLocator("login.submitbutton.xpath"))).click();

		ExamDetailsPage nav = new ExamDetailsPage(driver);
		nav.navigationExamDetails();
	}
}
