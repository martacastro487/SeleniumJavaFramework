package demo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.base.Function;

public class FluentWaitDemo {

	public static void main(String[] args) throws InterruptedException {
		test();
	}

	public static void test() throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://google.com");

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

		// 2) Escrever na caixa de pesquisa

		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("Abcd");
		searchBox.sendKeys(Keys.ENTER);

		driver.findElement(By.linkText("_cbuVaZaBBcaikdUPt5vy6AI_66")).click();

		// Waiting 30 seconds for an element to be present on the page, checking
		// for its presence once every 5 seconds.
		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30L))
				.pollingEvery(Duration.ofSeconds(2L)).ignoring(NoSuchElementException.class);

		WebElement element = wait.until(new Function<WebDriver, WebElement>() {
			@Override
			public WebElement apply(WebDriver driver) {
				WebElement linkElement = driver.findElement(By.linkText("_cbuVaZaBBcaikdUPt5vy6AI_66"));

				if (linkElement.isEnabled()) {
					System.out.println("Element Found");
				}
				return linkElement;
			}
		});

		element.click();

		Thread.sleep(3000);
		driver.quit();
	}

}
