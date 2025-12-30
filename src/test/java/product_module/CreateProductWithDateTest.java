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

public class CreateProductWithDateTest extends BaseClass {
	@Test
	public void createProductWithDateTest() throws EncryptedDocumentException, IOException, InterruptedException {

//		WebDriver driver = null;
//		
//		PropertyUtils pLib=new PropertyUtils();
//		ExcelUtils eLib=new ExcelUtils();
		//JavaUtils jLib=new JavaUtils();
		//WebDriverUtils wLib=new WebDriverUtils();

		// Read properties file
//		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Commondata.properties");
//		Properties p = new Properties();
//		p.load(fis);
//
//		String BROWSER = p.getProperty("browser");
//		String URL = p.getProperty("url");
//        String USERNAME = p.getProperty("username");
//		String PASSWORD = p.getProperty("password");
		
//		String BROWSER=pLib.readDataDromPropertyFile("browser");
//		String URL=pLib.readDataDromPropertyFile("url");
//		String USERNAME=pLib.readDataDromPropertyFile("username");
//		String PASSWORD=pLib.readDataDromPropertyFile("password");

		// Read Excel File
//		FileInputStream fi = new FileInputStream(".\\src\\test\\resources\\Tp30 testdata.xlsx");
//		Workbook wb = WorkbookFactory.create(fi);
//		Sheet sh = wb.getSheet("Products");
//
//		String ProductName = sh.getRow(0).getCell(1).getStringCellValue();
		String ProductName=eLib.readDataFromExcelFile("Products", 0, 1);
		String ProductCategory=eLib.readDataFromExcelFile("Products", 3, 1);

//		Date StartDate = sh.getRow(1).getCell(1).getDateCellValue();
//		Date EndDate = sh.getRow(2).getCell(1).getDateCellValue();
		
		Date StartDate = eLib.getDateCellValue("Products", 1, 1);
		
		Date EndDate = eLib.getDateCellValue("Products", 2, 1);
		
		
		//SimpleDateFormat is a concrete class used to format (convert to String) and parse (convert String to Date) using custom date patterns.
//		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//		String Start = sdf.format(StartDate);
//		String End = sdf.format(EndDate);
		String start = jLib.date(StartDate);
		String end = jLib.date(EndDate);
		

		// Launch browser
//		if (BROWSER.equalsIgnoreCase("chrome")) {
//			driver = new ChromeDriver();
//		} else if (BROWSER.equalsIgnoreCase("firefox")) {
//			driver = new FirefoxDriver();
//		} else {
//			driver = new EdgeDriver();
//		}

		//driver.manage().window().maximize();
		//wLib.maximizewindow(driver);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		wLib.waitForPageLoad(driver, 10);
//		driver.get(URL);

		// Login
//		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
//		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
//		driver.findElement(By.id("submitButton")).click();
//		LoginPage lp=new LoginPage(driver);
//		lp.loginPage(USERNAME, PASSWORD);

		// Navigate to Products
		//driver.findElement(By.linkText("Products")).click();
		HomePage hp=new HomePage(driver);
		hp.ClickOnProductLink();
		
		// Click Create Product
		//driver.findElement(By.xpath("//img[@title='Create Product...']")).click();
		ProductsPage pp=new ProductsPage(driver);
		pp.ClickOnProductsLookupImage();
		
		// Enter Product name
		//driver.findElement(By.name("productname")).sendKeys(ProductName);
		CreatingNewProductPage cnpp=new CreatingNewProductPage(driver);
		cnpp.CreateNewProductPage(ProductName, start, driver, ProductCategory, end);
		// Step 5: Enter Sales Start Date
		//driver.findElement(By.name("sales_start_date")).sendKeys(Start);

		// Scroll down
//		Actions act = new Actions(driver);
//		act.scrollByAmount(0, 200).perform();
		//wLib.scrollWebPage(driver, 0, 200);

		// Step 6: Select Product Category
		//WebElement cat = driver.findElement(By.name("productcategory"));
//		Select sec = new Select(cat);
//		sec.selectByVisibleText(ProductCategory);
		//wLib.dropdownUsingVisibleText(cat, ProductCategory);

		// Step 7: Enter Sales End Date
		//driver.findElement(By.name("sales_end_date")).sendKeys(End);

		// Step 8: Save
		//driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		// Validate
		WebElement actual1 = driver.findElement(By.className("lvtHeaderText"));
		String act = actual1.getText();
		wLib.waitUntilEleToBeVisible(driver, 10, actual1);
		Assert.assertTrue(act.contains(ProductName));
		System.out.println("Product information page displayed successfully!");
//		if (actual1.contains(ProductName)) {
//			System.out.println("Product information page displayed successfully!");
//		} else {
//			System.out.println("Product creation failed!");
//		}

		// Step 9: Logout
		//driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")).click();

		//WebElement signout = driver.findElement(By.linkText("Sign Out"));

//		Actions act1 = new Actions(driver);
//		act1.moveToElement(signout).click().perform();
		//wLib.mouseHoverAndClickOnElement(driver, signout);
		
		
//		hp.ClickOnAdministratorLink();
//		hp.ClickOnSignoutLink(driver);
//		Thread.sleep(2000);
//		driver.quit();

	}
}
