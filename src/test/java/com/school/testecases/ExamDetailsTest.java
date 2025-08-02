package com.school.testecases;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.schoolerp.base.BaseTest;
import com.schoolerp.pages.ConfigReader;
import com.schoolerp.pages.ExamDetailsPage;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExamDetailsTest extends BaseTest {

	@Test(dataProvider = "stadata", dataProviderClass = com.schoolerp.utils.ExcelUtil.class)
	public void createExamDetails(String examName, String shortName, String category, String className,
			String startDate, String endDate) {

		driver.findElement(By.xpath(ConfigReader.getLocator("login.username.xpath")))
				.sendKeys(ConfigReader.get("username"));
		driver.findElement(By.xpath(ConfigReader.getLocator("login.password.xpath")))
				.sendKeys(ConfigReader.get("password"));
		driver.findElement(By.xpath(ConfigReader.getLocator("login.submitbutton.xpath"))).click();

		ExamDetailsPage examPage = new ExamDetailsPage(driver);
		examPage.navigationExamDetails();
		examPage.ExamSetUp();
		examPage.addNew();
		examPage.enterExamName(examName);
		examPage.enterShortName(shortName);
		examPage.selectCategory(category);
		examPage.selectClassName(className);
		examPage.clickOnDash();

		// Format dates before sending
		String formattedStartDate = formatDateFromExcel(startDate);
		String formattedEndDate = formatDateFromExcel(endDate);

		examPage.enterStartDate(formattedStartDate);
		examPage.enterEndtDate(formattedEndDate);

		// Logs
		System.out.println("Exam name entered: " + examName);
		System.out.println("Short name entered: " + shortName);
		System.out.println("Category selected: " + category);
		System.out.println("Class selected: " + className);
		System.out.println("Start date (formatted): " + formattedStartDate);
		System.out.println("End date (formatted): " + formattedEndDate);

		// Save
		examPage.clickSaveButton();

		// Verification
		if (examPage.isSaveSuccessfull()) {
			System.out.println("Exam Saved Successfully.");
		} else if (examPage.isErrorDisplayed()) {
			System.out.println("Error occurred while saving the exam.");
			Assert.fail("Exam not saved due to error.");
		} else {
			System.out.println("Neither success nor known error appeared.");
			Assert.fail("Unknown issue occurred.");
		}
	}

	// Enhanced date formatter to handle multiple possible formats
	public String formatDateFromExcel(String excelDate) {
		try {
			// Try parsing common formats from Excel
			SimpleDateFormat[] formats = { new SimpleDateFormat("M/d/yyyy"), new SimpleDateFormat("MM/dd/yyyy"),
					new SimpleDateFormat("yyyy-MM-dd") // fallback format
			};

			for (SimpleDateFormat format : formats) {
				try {
					Date date = format.parse(excelDate);
					return new SimpleDateFormat("MM/dd/yyyy").format(date);
				} catch (ParseException ignored) {
					// Try next format
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return excelDate; // fallback if all parsing fails
	}

}
