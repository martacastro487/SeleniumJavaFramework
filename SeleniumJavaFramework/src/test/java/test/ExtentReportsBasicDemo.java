package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import pages.GoogleSearchPage;

public class ExtentReportsBasicDemo {

	private static WebDriver driver = null;

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// start reporters
		ExtentSparkReporter spark = new ExtentSparkReporter("extentReports.html");

		// create ExtentReports and attach reporter(s)
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(spark);

		// creates a toggle for the given test, adds all log events under it
		ExtentTest test1 = extent.createTest("Google Search Test One",
				"this is a test to validate google search funcionality");

		driver = new ChromeDriver();

		test1.log(Status.INFO, "Starting Test Case");
		driver.get("https://google.com/");
		test1.pass("Navigated to google.com");

		// 1) Tentar fechar/aceitar o popup de cookies (se aparecer)
		try {
			// Google mostra botões diferentes conforme região/idioma.
			// Estes XPaths tentam cobrir os casos mais comuns.
			By acceptAll = By.xpath(
					"//button[.//div[contains(.,'Aceitar tudo')] or contains(.,'Aceitar tudo') or contains(.,'Accept all') or contains(.,'I agree')]");
			By rejectAll = By.xpath(
					"//button[.//div[contains(.,'Rejeitar tudo')] or contains(.,'Rejeitar tudo') or contains(.,'Reject all')]");

			// espera pouco tempo só para o popup (para não atrasar quando não aparece)
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));

			if (!driver.findElements(acceptAll).isEmpty()) {
				shortWait.until(ExpectedConditions.elementToBeClickable(acceptAll)).click();
			} else if (!driver.findElements(rejectAll).isEmpty()) {
				shortWait.until(ExpectedConditions.elementToBeClickable(rejectAll)).click();
			}
		} catch (Exception e) {
			// Se não aparecer popup, segue normalmente
		}

		GoogleSearchPage.textbox_search(driver).sendKeys("Automation");
		test1.pass("Entered text in Searchbox");

		GoogleSearchPage.submit_search(driver);
		test1.pass("Pressed keyboard enter key");

		driver.close();
		driver.quit();
		test1.pass("Closed the browser");

		test1.info("Test completed");

		// creates a toggle for the given test, adds all log events under it
		ExtentTest test2 = extent.createTest("Google Search Test Two",
				"this is a test to validate google search funcionality");

		driver = new ChromeDriver();

		test2.log(Status.INFO, "Starting Test Case");
		driver.get("https://google.com/");
		test2.pass("Navigated to google.com");

		// 1) Tentar fechar/aceitar o popup de cookies (se aparecer)
		try {
			// Google mostra botões diferentes conforme região/idioma.
			// Estes XPaths tentam cobrir os casos mais comuns.
			By acceptAll = By.xpath(
					"//button[.//div[contains(.,'Aceitar tudo')] or contains(.,'Aceitar tudo') or contains(.,'Accept all') or contains(.,'I agree')]");
			By rejectAll = By.xpath(
					"//button[.//div[contains(.,'Rejeitar tudo')] or contains(.,'Rejeitar tudo') or contains(.,'Reject all')]");

			// espera pouco tempo só para o popup (para não atrasar quando não aparece)
			WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(3));

			if (!driver.findElements(acceptAll).isEmpty()) {
				shortWait.until(ExpectedConditions.elementToBeClickable(acceptAll)).click();
			} else if (!driver.findElements(rejectAll).isEmpty()) {
				shortWait.until(ExpectedConditions.elementToBeClickable(rejectAll)).click();
			}
		} catch (Exception e) {
			// Se não aparecer popup, segue normalmente
		}

		GoogleSearchPage.textbox_search(driver).sendKeys("Automation");
		test2.pass("Entered text in Searchbox");

		GoogleSearchPage.submit_search(driver);
		test2.fail("Pressed keyboard enter key");

		driver.close();
		driver.quit();
		test2.pass("Closed the browser");

		test2.info("Test completed");

		// calling flush writes everything to the log file
		extent.flush();

	}

}
