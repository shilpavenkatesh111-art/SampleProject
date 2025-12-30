package document_module;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


import org.testng.Assert;
import org.testng.annotations.Test;

import genericLibraries_Utility.BaseClass;

import genericLibraries_Utility.JavaUtils;

import objectRepo.CreatingNewDocumentPage;
import objectRepo.CreatingNewOpportunityPage;
import objectRepo.DocumentsPage;
import objectRepo.HomePage;
import objectRepo.OpportunitiesPage;

public class CreateDocumentWithDescriptionTest extends BaseClass {
	@Test(groups = "smoke")
	public void createDocumentWithDescriptionTest()
			throws InterruptedException, EncryptedDocumentException, IOException {
//		WebDriver driver=null;
//		
//		PropertyUtils pLib=new PropertyUtils();
//		ExcelUtils eLib=new ExcelUtils();
		//JavaUtils jLib = new JavaUtils();
//		WebDriverUtils wLib=new WebDriverUtils();

		// reading the data from the properties
//		FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\Commondata.properties");
//		Properties p=new Properties();
//		p.load(fis);
//		
//		String BROWSER=p.getProperty("browser");
//		String URL=p.getProperty("url");
//		String USERNAME=p.getProperty("username");
//		String PASSWORD=p.getProperty("password");

//		String BROWSER = pLib.readDataDromPropertyFile("browser");
//		String URL = pLib.readDataDromPropertyFile("url");
//		String USERNAME= pLib.readDataDromPropertyFile("username");
//		String PASSWORD = pLib.readDataDromPropertyFile("password");

		// read the data from excel
//		FileInputStream fi=new FileInputStream(".\\src\\test\\resources\\Tp30 testdata.xlsx");
//		Workbook wb = WorkbookFactory.create(fi);
//		Sheet sh = wb.getSheet("Documents");
//		String NameTile = sh.getRow(0).getCell(1).getStringCellValue();

		String NameTile = eLib.readDataFromExcelFile("Documents", 0, 1);
		String descipTitle = eLib.readDataFromExcelFile("Documents", 1, 1);

		// launch the browser
//		if(BROWSER.contains("chrome")) {
//			driver=new ChromeDriver();
//		}
//		else if(BROWSER.contains("firefox")) {
//			driver=new FirefoxDriver();
//		}
//		else {
//			driver=new EdgeDriver();
//		}

		// maximize the browser window
		// driver.manage().window().maximize();
//		wLib.maximizewindow(driver);
//		
//		//enter the url
//		driver.get(URL);
//		
//		//wait for to load the page
//		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		wLib.waitForPageLoad(driver, 10);

		// step 1: Login to application
//		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
//		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
//		driver.findElement(By.id("submitButton")).click();
//		LoginPage lp=new LoginPage(driver);
//		lp.loginPage(USERNAME, PASSWORD);

		// step 2: Navigate to Home Page Click on 'Document' link
		// driver.findElement(By.linkText("Documents")).click();
		HomePage hp = new HomePage(driver);
		hp.ClickOnDocumentLink();

		// step 3: click on 'Create Document' Lookup image
		// driver.findElement(By.xpath("//img[@title='Create Document...']")).click();
		DocumentsPage dp = new DocumentsPage(driver);
		dp.ClickOnDocumentLookupImage();

		// step 4: Enter the 'title' text field
		// driver.findElement(By.name("notes_title")).sendKeys(NameTile);
		CreatingNewDocumentPage cndp = new CreatingNewDocumentPage(driver);
		cndp.CreateNewDocumentPage(NameTile, driver);

		Thread.sleep(2000);
		// step 5: Enter the 'Description' text area field

//		WebElement frame = driver.findElement(By.xpath("//iframe[@title='Rich text editor, notecontent, press ALT 0 for help.']"));
//		wLib.switchToChildFrame(driver, frame);
//		
//		driver.findElement(By.xpath("//body[@class='cke_show_borders']")).sendKeys("Providing the necessary details about the company");
//		Thread.sleep(2000);
//		//driver.switchTo().defaultContent();
//		wLib.switchToMainFrame(driver);

		// step 6: Click on 'Save' button
		// driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();

		// validating the actual result
		WebElement actual1 = driver.findElement(By.className("dvHeaderText"));
		String act = actual1.getText();
		
		wLib.waitUntilEleToBeVisible(driver, 10, actual1);
		Assert.assertTrue(act.contains(NameTile));
		System.out.println("Document information page is successfully displayed!");
//		if (actual1.contains(NameTile)) {
//			System.out.println("Document information page is successfully displayed!");
//		} else {
//			System.out.println("does not exist!");
//		}

		// step 7: Click on 'Administrator
		// driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']")).click();

		// step 8: Click on 'SignOut'
		// WebElement signout = driver.findElement(By.linkText("Sign Out"));

		// use actions class to move the element to signout and Click on 'SignOut'
//			    Actions act=new Actions(driver);
//			    act.moveToElement(signout).click().perform();
		// wLib.mouseHoverAndClickOnElement(driver, signout);

//			hp.ClickOnAdministratorLink();
//			hp.ClickOnSignoutLink(driver);
//			Thread.sleep(2000);
//			driver.quit();
		//Assert.fail();

	}
	
	}

