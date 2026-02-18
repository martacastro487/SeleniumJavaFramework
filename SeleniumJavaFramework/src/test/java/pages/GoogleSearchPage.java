package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class GoogleSearchPage {

	private static WebElement element = null;

	public static WebElement textbox_search(WebDriver driver) {
		element = driver.findElement(By.name("q"));
		return element;
	}

	// em vez de devolver botão, faz a ação
	public static void submit_search(WebDriver driver) {
		textbox_search(driver).sendKeys(Keys.ENTER);
	}
}
