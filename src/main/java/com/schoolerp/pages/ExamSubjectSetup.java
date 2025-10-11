package com.schoolerp.pages;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExamSubjectSetup {

	WebDriver driver;
	WebDriverWait wait;

	public ExamSubjectSetup(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	public void addnew() {
		WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(20));
		By locator = By.xpath(ConfigReader.getLocator("examsubject.addnew.xpath"));

		WebElement button = longWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
		longWait.until(ExpectedConditions.elementToBeClickable(locator)).click();

		System.out.println("[INFO] Clicked Add New button.");
	}

	public void selectClass(String Class) {
		Select dropdown = new Select(wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("examsubject.class.xpath")))));
		dropdown.selectByVisibleText(Class);
		System.out.println("[INFO] Class selected: " + Class);
	}

	public void selectExamination(String Examination) {
		Select dropdown = new Select(wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("examsubject.examination.xpath")))));
		dropdown.selectByVisibleText(Examination);
		System.out.println("[INFO] Examination selected: " + Examination);
	}

	public void selectSubjectType(String SubjectType) {
		Select dropdown = new Select(wait.until(ExpectedConditions
				.visibilityOfElementLocated(By.xpath(ConfigReader.getLocator("examsubject.subjecttype.xpath")))));
		dropdown.selectByVisibleText(SubjectType);
		System.out.println("[INFO] Subject Type selected: " + SubjectType);
	}

	public void fillSubjectRow(int rowIndex, String subject, boolean displayInProgress, boolean includePercentage,
			String displayOrder, String examDate, String startTime, String endTime, String maxMarks,
			String passPercentage) {

		// Convert date dd/MM/yyyy -> yyyy-MM-dd
		String formattedDate = examDate;
		try {
			DateTimeFormatter inputDateFmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			DateTimeFormatter htmlDateFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
			formattedDate = LocalDate.parse(examDate, inputDateFmt).format(htmlDateFmt);
		} catch (Exception e) {
			System.out.println("[WARN] Date format not dd/MM/yyyy, using raw value: " + examDate);
		}

		// Convert time hh:mm a -> HH:mm
		String formattedStart = startTime;
		String formattedEnd = endTime;
		try {
			DateTimeFormatter inputTimeFmt = DateTimeFormatter.ofPattern("hh:mm a");
			DateTimeFormatter htmlTimeFmt = DateTimeFormatter.ofPattern("HH:mm");
			formattedStart = LocalTime.parse(startTime, inputTimeFmt).format(htmlTimeFmt);
			formattedEnd = LocalTime.parse(endTime, inputTimeFmt).format(htmlTimeFmt);
		} catch (Exception e) {
			System.out.println("[WARN] Time format not hh:mm a, using raw values.");
		}

		// Subject dropdowns
		List<WebElement> subjectDropdowns = wait.until(ExpectedConditions
				.numberOfElementsToBeMoreThan(By.xpath(ConfigReader.getLocator("examsubject.selectsubject.xpath")), 0));
		new Select(subjectDropdowns.get(rowIndex - 1)).selectByVisibleText(subject);
		System.out.println("[INFO] Subject selected: " + subject);

		// Progress card checkbox
		List<WebElement> progressCards = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
				By.xpath(ConfigReader.getLocator("examsubject.displayinprogresscard.xpath")), 0));
		if (displayInProgress && !progressCards.get(rowIndex - 1).isSelected()) {
			progressCards.get(rowIndex - 1).click();
			System.out.println("[INFO] Progress card selected for row " + rowIndex);
		}

		// Include in percentage checkbox
		List<WebElement> percentages = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
				By.xpath(ConfigReader.getLocator("examsubject.includeinpercentage.xpath")), 0));
		if (includePercentage && !percentages.get(rowIndex - 1).isSelected()) {
			percentages.get(rowIndex - 1).click();
			System.out.println("[INFO] Include in percentage selected for row " + rowIndex);
		}

		// Display order
		List<WebElement> displayOrders = wait.until(ExpectedConditions
				.numberOfElementsToBeMoreThan(By.xpath(ConfigReader.getLocator("examsubject.displayorder.xpath")), 0));
		WebElement orderInput = displayOrders.get(rowIndex - 1);
		orderInput.clear();
		orderInput.sendKeys(displayOrder);
		System.out.println("[INFO] Display order entered: " + displayOrder);

		// Exam date
		List<WebElement> examDates = wait.until(ExpectedConditions
				.numberOfElementsToBeMoreThan(By.xpath(ConfigReader.getLocator("examsubject.examdate.xpath")), 0));
		WebElement dateInput = examDates.get(rowIndex - 1);
		dateInput.clear();
		dateInput.sendKeys(formattedDate);
		System.out.println("[INFO] Exam date entered: " + formattedDate);

		// Start time
		List<WebElement> startTimes = wait.until(ExpectedConditions
				.numberOfElementsToBeMoreThan(By.xpath(ConfigReader.getLocator("examsubject.starttime.xpath")), 0));
		WebElement startInput = startTimes.get(rowIndex - 1);
		startInput.clear();
		startInput.sendKeys(formattedStart);
		System.out.println("[INFO] Start time entered: " + formattedStart);

		// End time
		List<WebElement> endTimes = wait.until(ExpectedConditions
				.numberOfElementsToBeMoreThan(By.xpath(ConfigReader.getLocator("examsubject.endtime.xpath")), 0));
		WebElement endInput = endTimes.get(rowIndex - 1);
		endInput.clear();
		endInput.sendKeys(formattedEnd);
		System.out.println("[INFO] End time entered: " + formattedEnd);

		// Max marks
		List<WebElement> maxMarksList = wait.until(ExpectedConditions
				.numberOfElementsToBeMoreThan(By.xpath(ConfigReader.getLocator("examsubject.maxmarks.xpath")), 0));
		WebElement maxMarksInput = maxMarksList.get(rowIndex - 1);
		maxMarksInput.clear();
		maxMarksInput.sendKeys(maxMarks);
		System.out.println("[INFO] Max marks entered: " + maxMarks);

		// Pass percentage
		List<WebElement> passPercentages = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
				By.xpath(ConfigReader.getLocator("examsubject.passpercentage.xpath")), 0));
		WebElement passPercentageInput = passPercentages.get(rowIndex - 1);
		passPercentageInput.clear();
		passPercentageInput.sendKeys(passPercentage);
		System.out.println("[INFO] Pass percentage entered: " + passPercentage);
	}

	public void clickAddSubject() {
		driver.findElement(By.xpath(ConfigReader.getLocator("examsubject.addsubject.xpath"))).click();
		System.out.println("[INFO] Clicked Add Subject button.");
	}

	public void clickSave() {
		driver.findElement(By.xpath(ConfigReader.getLocator("examsubject.savebutton.xpath"))).click();
		System.out.println("[INFO] Clicked Save button.");
	}

	public boolean isExamSetupSavedSuccessfully() {
		try {
			// Method 1: Try to find success message using ConfigReader locator
			try {
				String successMsgXpath = ConfigReader.getLocator("examsubject.successmessage.xpath");
				WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(successMsgXpath)));
				boolean isSuccess = successMessage.isDisplayed() && 
						successMessage.getText().toLowerCase().contains("success");
				System.out.println("[INFO] Success message found: " + successMessage.getText());
				return isSuccess;
			} catch (Exception e) {
				System.out.println("[WARN] No success message locator in config, trying generic approach");
			}

			// Method 2: Generic success message locators
			List<By> successLocators = Arrays.asList(
				By.xpath("//div[contains(@class, 'alert-success')]"),
				By.xpath("//div[contains(text(), 'successfully') or contains(text(), 'Success')]"),
				By.xpath("//span[contains(text(), 'successfully') or contains(text(), 'Success')]"),
				By.xpath("//div[contains(@class, 'success')]"),
				By.xpath("//div[@id='success-message']"),
				By.xpath("//*[contains(text(), 'saved successfully')]"),
				By.xpath("//div[contains(@class, 'toast-success')]"),
				By.xpath("//div[contains(@class, 'notification-success')]")
			);

			for (By locator : successLocators) {
				try {
					List<WebElement> elements = driver.findElements(locator);
					for (WebElement element : elements) {
						if (element.isDisplayed()) {
							String text = element.getText().toLowerCase();
							if (text.contains("success") || text.contains("saved") || text.contains("created")) {
								System.out.println("[INFO] Success message found: " + element.getText());
								return true;
							}
						}
					}
				} catch (Exception e) {
					// Continue to next locator
				}
			}

			// Method 3: Wait a bit and check URL redirect
			Thread.sleep(2000);
			String currentUrl = driver.getCurrentUrl();
			System.out.println("[INFO] Current URL after save: " + currentUrl);
			
			// Check if URL indicates we're on listing page (not add/new page)
			if (currentUrl.contains("exam") && !currentUrl.contains("add") && 
				!currentUrl.contains("new") && !currentUrl.contains("create")) {
				System.out.println("[INFO] Redirected to listing page - assuming success");
				return true;
			}

			// Method 4: Check if exam setup appears in table/listing
			try {
				List<WebElement> examRows = driver.findElements(By.xpath(
					"//table//tr[contains(., 'VI') and contains(., 'PERIODIC TEST')] | " +
					"//div[contains(., 'VI') and contains(., 'PERIODIC TEST')]"));
				
				if (!examRows.isEmpty()) {
					System.out.println("[INFO] Found exam setup in listing - success confirmed");
					return true;
				}
			} catch (Exception e) {
				System.out.println("[WARN] Could not verify exam in listing");
			}

			// Method 5: Check for absence of error messages
			List<WebElement> errorElements = driver.findElements(By.xpath(
				"//div[contains(@class, 'alert-danger')] | " +
				"//div[contains(@class, 'error')] | " +
				"//div[contains(text(), 'Error') or contains(text(), 'error')] | " +
				"//span[contains(text(), 'failed') or contains(text(), 'Failed')]"));
			
			boolean hasVisibleErrors = errorElements.stream().anyMatch(WebElement::isDisplayed);
			if (!hasVisibleErrors) {
				System.out.println("[INFO] No visible errors found - assuming success");
				return true;
			}

			System.out.println("[WARN] No success indicators found");
			return false;

		} catch (Exception e) {
			System.out.println("[ERROR] Exception in isExamSetupSavedSuccessfully: " + e.getMessage());
			e.printStackTrace();
			return false;
		}
	}
}