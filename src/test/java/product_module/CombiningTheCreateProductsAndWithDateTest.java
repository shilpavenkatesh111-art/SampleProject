package product_module;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import static org.testng.Assert.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import genericLibraries_Utility.BaseClass;
import genericLibraries_Utility.ExcelUtils;
import genericLibraries_Utility.JavaUtils;
import genericLibraries_Utility.PropertyUtils;
import genericLibraries_Utility.WebDriverUtils;
import objectRepo.CreatingNewProductPage;
import objectRepo.HomePage;
import objectRepo.LoginPage;
import objectRepo.ProductsPage;

public class CombiningTheCreateProductsAndWithDateTest extends BaseClass {
	@Test(groups = "smoke")
	public void createProductsTest() throws IOException, InterruptedException {

		//JavaUtils jLib = new JavaUtils();

		String ProductName = eLib.readDataFromExcelFile("Products", 0, 1) + jLib.getRandomNo();

		HomePage hp = new HomePage(driver);
		hp.ClickOnProductLink();

		ProductsPage pp = new ProductsPage(driver);
		pp.ClickOnProductsLookupImage();

		CreatingNewProductPage cnpp = new CreatingNewProductPage(driver);
		cnpp.CreateNewProductPage(ProductName);

		WebElement actual1 = driver.findElement(By.className("lvtHeaderText"));
		String act = actual1.getText();
		wLib.waitUntilEleToBeVisible(driver, 10, actual1);
		assertTrue(act.contains(ProductName));
		System.out.println("Product information page is successfully displayed!");
//		if(actual1.contains(ProductName)) {
//			System.out.println("Product information page is successfully displayed!");
//		}
//		else {
//			System.out.println("does not exist!");
//		}

	}

	@Test( dependsOnMethods = "createProductsTest", groups = "regression")
	public void createProductWithDateTest() throws EncryptedDocumentException, IOException, InterruptedException {

		//JavaUtils jLib = new JavaUtils();

		String ProductName = eLib.readDataFromExcelFile("Products", 0, 1);
		String ProductCategory = eLib.readDataFromExcelFile("Products", 3, 1);

		Date StartDate = eLib.getDateCellValue("Products", 1, 1);

		Date EndDate = eLib.getDateCellValue("Products", 2, 1);

		// SimpleDateFormat is a concrete class used to format (convert to String) and
		// parse (convert String to Date) using custom date patterns.
		//SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		//String Start = sdf.format(StartDate);
		//String End = sdf.format(EndDate);
		String start = jLib.date(StartDate);
		String end = jLib.date(EndDate);

		HomePage hp = new HomePage(driver);
		hp.ClickOnProductLink();

		ProductsPage pp = new ProductsPage(driver);
		pp.ClickOnProductsLookupImage();

		CreatingNewProductPage cnpp = new CreatingNewProductPage(driver);
		cnpp.CreateNewProductPage(ProductName, start, driver, ProductCategory, end);

		WebElement actual1 = driver.findElement(By.className("lvtHeaderText"));
		String act = actual1.getText();
		wLib.waitUntilEleToBeVisible(driver, 10, actual1);
		Assert.assertTrue(act.contains(ProductName));
		System.out.println("Product information page displayed successfully!");
	}
}
