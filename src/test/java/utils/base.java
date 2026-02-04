package utils;

import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class base {

	public WebDriver driver;
	Properties prop;
	static final int WAITTIME = 2000;
//	ExtentSparkReporter extSparkReport;
//	public ExtentReports extReports;
//	public ExtentTest extTest;
//
//	@BeforeClass
//	public void setUp() {
//		extSparkReport = new ExtentSparkReporter("reports/ExtentReport.html");
//		extReports = new ExtentReports();
//		extReports.attachReporter(extSparkReport);
//		LoggerHandler.info("Extent Report is initialized");
//
//		launchBrowser();
//		LoggerHandler.info("Browser launched and URL is opened");
//	}
//
//	@AfterClass
//	public void afterClass() {
//		extReports.flush();
//		LoggerHandler.info("Extent Report has been writter");
//		driver.quit();
//		LoggerHandler.info("Browser is closed");
//	}

	public void launchBrowser() {
		prop = PropertyReader.readProperty();

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_leak_detection", false);
		ChromeOptions options = new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);

		String browserName = prop.getProperty("Browser");

		if (browserName.equalsIgnoreCase("ChroMe"))
			driver = new ChromeDriver(options);
		else if (browserName.equalsIgnoreCase("fiRefoX"))
			driver = new FirefoxDriver();
		else if (browserName.equalsIgnoreCase("EdGE"))
			driver = new EdgeDriver();
		else
			System.out.println("Invalid browser name, pls enter valid broser name");

		driver.manage().window().maximize();
		driver.get(prop.getProperty("URL"));
	}

	public static void wait(int sec) {
		try {
			Thread.sleep(WAITTIME * sec);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}
