package product_module;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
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

public class CreateProductsTest extends BaseClass {
	@Test(groups = "smoke")
	public void createProductsTest() throws IOException, InterruptedException {

		JavaUtils jLib = new JavaUtils();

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
		Assert.assertTrue(act.contains(ProductName));
		System.out.println("Product information page is successfully displayed!");

	}
}
