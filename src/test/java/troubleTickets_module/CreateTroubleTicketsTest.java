package troubleTickets_module;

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
import genericLibraries_Utility.PropertyUtils;
import genericLibraries_Utility.WebDriverUtils;
import objectRepo.CreatingNewTicketPage;
import objectRepo.HomePage;
import objectRepo.LoginPage;
import objectRepo.TroubleTicketsPage;

public class CreateTroubleTicketsTest extends BaseClass {
	@Test(groups = "smoke")
	public void createTroubleTicketsTest() throws IOException, InterruptedException {

		String title = eLib.readDataFromExcelFile("Trouble Ticket", 0, 1);
		String Priority = eLib.readDataFromExcelFile("Trouble Ticket", 1, 1);
		String Severity = eLib.readDataFromExcelFile("Trouble Ticket", 2, 1);
		String Category = eLib.readDataFromExcelFile("Trouble Ticket", 3, 1);

		HomePage hp = new HomePage(driver);
		hp.ClickOnTroubleTicketsLink();

		TroubleTicketsPage ttp = new TroubleTicketsPage(driver);
		ttp.ClickOnTroubleTicketsLookupImage();

		CreatingNewTicketPage cntp = new CreatingNewTicketPage(driver);
		cntp.CreateNewTicketPage(title, Priority, Severity, Category);

		// validating the result
		WebElement actualResult = driver.findElement(By.className("dvHeaderText"));

		String act = actualResult.getText();
		wLib.waitUntilEleToBeVisible(driver, 10, actualResult);

		Assert.assertTrue(act.contains(title));
		System.out.println("Ticket information page displayed successfully!");

	}
}
