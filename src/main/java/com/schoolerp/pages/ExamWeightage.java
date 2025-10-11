package com.schoolerp.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExamWeightage {

	WebDriver driver;
	WebDriverWait wait;

	public ExamWeightage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	}

	public void setUpExamWeightage() {
		WebElement setUpExamWeightage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("examweightage.setup.xpath"))));
		setUpExamWeightage.click();
	}

	public void addNew() {
		WebElement addNew = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("examweightage.addnew.xpath"))));
		addNew.click();
	}

	public void selectClassName(String className) {
		Select dropdown = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("examweightage.class.xpath")))));
		dropdown.selectByVisibleText(className);

	}

	public void SelectTermName(String TermName) {
		Select TermName1 = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("examweightage.term.xpath")))));
		TermName1.selectByVisibleText(TermName);

	}

	public void SelectExamName(String ExamName) {
		Select ExamName1 = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("examweightage.examname.xpath")))));
		ExamName1.selectByVisibleText(ExamName);
	}
	public void addWeightage(String weightage) {
		WebElement weightage1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("examweightage.weightagepercentage.xpath"))));
		weightage1.sendKeys(weightage);
		
	}
	public void clickSaveButton() {
		WebElement saveButton = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath(ConfigReader.getLocator("examweightage.savebutton.xpath"))));
		saveButton.click();
	}
	public boolean isSaveSuccessfull() {
		try {
			WebElement successMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert']")));
			return successMsg.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
	
	public boolean isErrorDisplayed() {
		try {
			WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.xpath("//div[contains(text(),'Exam weightage details already exist for Term: TER')]")));
			return errorMsg.isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}
	public String getErrorMessage() {
	    try {
	        WebElement errorMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                By.xpath("//div[contains(text(),'Exam weightage details already exist for Term: TER')]")));
	        return errorMsg.getText();
	    } catch (Exception e) {
	        return null;  // means no error found
	    }
	}

}
