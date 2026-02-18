package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ExcelDataProvider {

	WebDriver driver = null;

	@BeforeTest
	public void setUpTest() {

		driver = new ChromeDriver();
	}

	@Test(dataProvider = "test1data")
	public void test1(String username, String password) {
		System.out.println(username + "  |  " + password);

		driver.get("https://opensource-demo.orangehrmlive.com/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys(username);

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password"))).sendKeys(password);

	}

	@DataProvider(name = "test1data")
	public Object[][] getData() {
		String excelPath = "C:\\Users\\MartaCastro\\eclipse-workspace\\SeleniumJavaFramework\\excel\\data.xlsx";

		Object data[][] = testData(excelPath, "Sheet1");
		return data;
	}

	public static Object[][] testData(String excelPath, String sheetName) {

		ExcelUtils excel = new ExcelUtils(excelPath, sheetName);

		int rowCount = excel.getRowCount();
		int colCount = excel.getColCount();

		Object data[][] = new Object[rowCount - 1][colCount];

		for (int i = 1; i < rowCount; i++) {
			for (int j = 0; j < colCount; j++) {

				String cellData = excel.getCellData(i, j);
				// System.out.print(cellData + " | ");
				data[i - 1][j] = cellData;
			}
			System.out.println();
		}
		return data;
	}

}
