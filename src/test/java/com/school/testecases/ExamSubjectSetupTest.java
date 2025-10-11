package com.school.testecases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.schoolerp.base.BaseTest;
import com.schoolerp.pages.ConfigReader;
import com.schoolerp.pages.ExamDetailsPage;
import com.schoolerp.pages.ExamSubjectSetup;

public class ExamSubjectSetupTest extends BaseTest {

	@BeforeClass
	protected void loginAndNavigate() {
		driver.findElement(By.xpath(ConfigReader.getLocator("login.username.xpath")))
				.sendKeys(ConfigReader.get("username"));
		driver.findElement(By.xpath(ConfigReader.getLocator("login.password.xpath")))
				.sendKeys(ConfigReader.get("password"));
		driver.findElement(By.xpath(ConfigReader.getLocator("login.submitbutton.xpath"))).click();

		ExamDetailsPage nav = new ExamDetailsPage(driver);
		nav.navigationExamDetails();
	}

	@Test(priority = 1, groups = { "smoke",
			"exam" }, description = "verify adding the exam setup with multiple subjects")
	public void testAddExamSubjectSetup() {
		ExamSubjectSetup examSetup = new ExamSubjectSetup(driver);

		examSetup.addnew();
		examSetup.selectClass("VI");
		examSetup.selectExamination("PERIODIC TEST");
		examSetup.selectSubjectType("Scholastic");

		// Add first subject
		examSetup.fillSubjectRow(1, "English", true, true, "1", "08/09/2025", "09:00AM", "10:00AM", "50", "35");

		examSetup.clickAddSubject();
		examSetup.fillSubjectRow(2, "MATHEMATICS", true, true, "2", "08/10/2025", "09:00AM", "10:00AM", "50", "35");

		examSetup.clickAddSubject();
		examSetup.fillSubjectRow(3, "II LANG", true, true, "3", "08/10/2025", "10:00AM", "11:00AM", "50", "35");

		examSetup.clickSave();
		 
		// using the new method with explicit timeout
		
		boolean isSuccesss = examSetup.isExamSetupSavedSuccessfully();
		
		Assert.assertTrue(isSuccesss, "Exam subject setup should be saved successfully");
		}
}
