package opportunity_module;

import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import genericLibraries_Utility.BaseClass;
import genericLibraries_Utility.ExcelUtils;
import genericLibraries_Utility.JavaUtils;
import genericLibraries_Utility.PropertyUtils;
import genericLibraries_Utility.WebDriverUtils;
import objectRepo.CreatingNewOpportunityPage;
import objectRepo.HomePage;
import objectRepo.LoginPage;
import objectRepo.OpportunitiesPage;

public class CreateOpportunitiesTest extends BaseClass {
	@Test(groups = "regression")
	public void createOpportunitiesTest() throws EncryptedDocumentException, IOException, InterruptedException {

		//JavaUtils jLib = new JavaUtils();

		String OpportunityName = eLib.readDataFromExcelFile("opportunity", 0, 1) + jLib.getRandomNo();
		String Organization = eLib.readDataFromExcelFile("opportunity", 1, 1);

		HomePage hp = new HomePage(driver);
		hp.ClickOnOpportunityLink();

		OpportunitiesPage op = new OpportunitiesPage(driver);
		op.ClickOnOpportunitiesLookupImage();

		CreatingNewOpportunityPage cnop = new CreatingNewOpportunityPage(driver);
		cnop.CreateNewOpportunityPage(OpportunityName, driver, Organization);

		WebElement actual1 = driver.findElement(By.className("dvHeaderText"));
		String act = actual1.getText();
		wLib.waitUntilEleToBeVisible(driver, 10, actual1);
		Assert.assertTrue(act.contains(OpportunityName));
		System.out.println("Opportunity information page displayed is successfully!");
		

	}
}
