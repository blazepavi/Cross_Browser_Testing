package Cross_Browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class crossbrowsertesting {
	WebDriver driver;
	String BaseUrl = "https://www.easycalculation.com/";

	@Parameters({ "browserName" })
	@BeforeTest
	public void setUp(String browserName) {
		System.out.println("Browser name is:" + browserName);
		if (browserName.equalsIgnoreCase("Chrome")) {
			System.setProperty("webdriver.chrome.driver", "C:\\Selenium_Complete_Programmes\\CrossBrowserTesting\\chromebrowser\\chromedriver.exe");
			driver = new ChromeDriver();
		} else if (browserName.equalsIgnoreCase("FF")) {
			System.setProperty("webdriver.gecko.driver", "C:\\Selenium_Complete_Programmes\\CrossBrowserTesting\\firefoxbrowser\\geckodriver.exe");
			driver = new FirefoxDriver();
		} else if (browserName.equalsIgnoreCase("Edge")) {
			System.setProperty("webdriver.edge.driver", "C:\\Selenium_Complete_Programmes\\CrossBrowserTesting\\edgebrowser\\msedgedriver.exe");
			driver = new EdgeDriver();
		}
	}

	@Test
	public void BrowserTest() throws Exception {
		driver.get(BaseUrl);
		driver.manage().window().maximize();
		Thread.sleep(5000);
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}
}