package test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pages.GoogleSearchPage;

public class GoogleSearchTest {

	private static WebDriver driver = null;

	public static void main(String[] args) {
		googleSearch();
	}

	public static void googleSearch() {

		driver = new ChromeDriver();
		// go to google
		driver.get("https://google.com/");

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

		GoogleSearchPage.textbox_search(driver).sendKeys("Automation Step by Step");

		GoogleSearchPage.submit_search(driver);

		// close browser
		driver.close();

		System.out.println("Test Completed Successfuly!");

	}

}
