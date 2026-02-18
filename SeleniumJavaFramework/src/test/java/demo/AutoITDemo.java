package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoITDemo {

	public static void main(String[] args) throws Exception {
		test();
	}

	@SuppressWarnings("deprecation")
	public static void test() throws Exception {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.tutorialspoint.com/selenium/practice/upload-download.php?utm_source=chatgpt.com");

		driver.findElement(By.id("uploadFile")).click();

		Runtime.getRuntime().exec("C:/Users/MartaCastro/Desktop/FileUploadScript.exe/");

		Thread.sleep(3000);
		driver.quit();
	}
}
