import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.ie.InternetExplorerOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DesiredCapabilities_Demo {

	public static void main(String[] args) {

		InternetExplorerOptions options = new InternetExplorerOptions();
		options.introduceFlakinessByIgnoringSecurityDomains(); // equivalente ao ignoreProtectedModeSettings

		WebDriver driver = new InternetExplorerDriver(options);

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

		// enter text in search textbox
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("ABCD");
		searchBox.sendKeys(Keys.ENTER);

		driver.close();
		driver.quit();

	}

}
