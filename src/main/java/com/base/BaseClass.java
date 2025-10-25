package com.base;

import java.awt.Desktop;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.testng.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public abstract class BaseClass {

	public static WebDriver driver;
	public static Actions action;
	public static Robot robot;
	public static JavascriptExecutor js;
	public static WebDriverWait wait;
	public static Select select;
	public static ExtentReports extentReports;
	public static File file;

	protected static WebDriver launchBrowser(String browserName) {

		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if (browserName.equalsIgnoreCase("firefox")) {
				driver = new EdgeDriver();
			} else if (browserName.equalsIgnoreCase("edge")) {
				driver = new FirefoxDriver();
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING BRIWSER LAUNCH");
		}

		driver.manage().window().maximize();
		return driver;
	}

	protected static void launchUrl(String url) {

		try {
			driver.get(url);
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING URL LAUNCH");
		}

	}

	protected static void passInput(WebElement element, String value) {

		try {
			element.clear();
			element.sendKeys(value);
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING VALUE PASSING");
		}

	}

	protected static void clickOnElement(WebElement element) {
		try {
			element.click();
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING ELEMENT CLICK");
			// System.out.println(e);
		}

	}

	protected static void closeBrowser(String value) {
		try {

			if (value.equalsIgnoreCase("quit")) {
				driver.quit();
			} else if (value.equalsIgnoreCase("close")) {
				driver.close();
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING BROWSER TERMINATION");
		}

	}

	protected static void selectOptions(WebElement element, String type, String value) {
		try {
			select = new Select(element);
			if (type.equalsIgnoreCase("text")) {
				select.selectByVisibleText(value);
			} else if (type.equalsIgnoreCase("index")) {
				select.selectByIndex(Integer.parseInt(value));
			} else if (type.equalsIgnoreCase("value")) {
				select.selectByValue(value);
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING VALUE SELECTING");
		}
	}

	protected static void windowHandles(int num) {
		try {
			List<String> allWindow = new ArrayList(driver.getWindowHandles());
			driver.switchTo().window(allWindow.get(num));
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING WINDOWS HANDLING");
		}
	}

	protected static void navigateTo(String url) {
		try {
			driver.navigate().to(url);
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING NAVIGATE TO WINDOW");
		}

	}

	protected static void navigeteWindow(String type) {
		try {
			if (type.equalsIgnoreCase("back")) {
				driver.navigate().back();
			} else if (type.equalsIgnoreCase("forward")) {
				driver.navigate().forward();
			} else if (type.equalsIgnoreCase("refresh")) {
				driver.navigate().refresh();
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING WINDOW NAVIGATION");
		}
	}

	protected static String handleAlerts(String type) {
		try {
			Alert a = driver.switchTo().alert();
			if (type.equalsIgnoreCase("accept")) {
				a.accept();
			} else if (type.equalsIgnoreCase("dismiss")) {
				a.dismiss();
			} else if (type.equalsIgnoreCase("text")) {
				String text = a.getText();
				return text;
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING ALERT HANDLING");
		}
		return null;
	}

	protected static void alertPassInput(String type, String value) {
		try {
			Alert a = driver.switchTo().alert();
			a.sendKeys(value);

		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING ALERT HANDLING");
		}
	}

	protected static void actionsPerfom(WebElement element, String type) {
		try {
			action = new Actions(driver);
			if (type.equalsIgnoreCase("mouseover")) {
				action.moveToElement(element).perform();

			} else if (type.equalsIgnoreCase("right click")) {
				action.contextClick(element).perform();

			} else if (type.equalsIgnoreCase("double click")) {
				action.doubleClick(element).perform();

			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING PERFORMING ACTION");
		}
	}

	protected static void actionDragDrop(WebElement srcElement, WebElement desElement) {
		try {
			action = new Actions(driver);
			action.dragAndDrop(srcElement, desElement);
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING PERFORMING ACTION");
		}
	}

	protected static void frameSwitch(String value) {
		try {
			if (value.equalsIgnoreCase("index")) {
				driver.switchTo().frame(Integer.parseInt(value));
			} else if (value.equalsIgnoreCase("value")) {
				driver.switchTo().frame(value);
			} else if (value.equalsIgnoreCase("parent frame")) {
				driver.switchTo().parentFrame();
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING SWITCHING FRAMES");
		}

	}

	protected static void robotKey(int key) {
		try {
			robot = new Robot();
			robot.keyPress(key);
			robot.keyRelease(key);
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING PERFORM KEY FUNCTIONS");
		}
	}

	protected static boolean elementStates(String value, WebElement element) {
		try {
			if (value.equalsIgnoreCase("is enabled")) {
				return element.isEnabled();
			} else if (value.equalsIgnoreCase("is displayed")) {
				return element.isDisplayed();
			} else if (value.equalsIgnoreCase("is selected")) {
				return element.isSelected();
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING CHECK ELEMENT STATES");
		}
		return false;
	}

	protected static List<WebElement> getOptions(WebElement element) {
		try {
			select = new Select(element);
			List<WebElement> options = select.getOptions();
			return options;
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING OPTIONS GET");
		}
		return null;
	}

	protected static String getWebPageFunctions(String value) {
		try {
			if (value.equalsIgnoreCase("title")) {
				return driver.getTitle();
			} else if (value.equalsIgnoreCase("current url")) {
				return driver.getCurrentUrl();
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING WEBPAGE DETAILS GET");
		}
		return null;
	}

	protected static String getText(WebElement element) {
		try {
			return element.getText();
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING WEBPAGE DETAILS GET");
		}
		return null;
	}

	protected static void implicitWait(int sec) {
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING IMPLICITY WAIT");
		}
	}

	protected static void explicitWait(WebElement element, int sec) {
		try {
			wait = new WebDriverWait(driver, Duration.ofSeconds(sec));
			wait.until(ExpectedConditions.visibilityOf(element));
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING EXPLICIT WAIT");
		}
		
	}

	protected static void scroll(WebElement element, String value) {
		try {
			js = (JavascriptExecutor) driver;
			if (value.equalsIgnoreCase("scroll down")) {
				js.executeScript("arguments[0].scrollIntoView(true)", element);
			} else if (value.equalsIgnoreCase("scroll up")) {
				js.executeScript("arguments[0].scrollIntoView(false)", element);
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING SCROLL ELEMENT");
		}
	}

	protected static WebElement getFirstSelectedOption(WebElement element) {
		try {
			select = new Select(element);
			return select.getFirstSelectedOption();

		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING GET SELECTED OPTIONS");
		}
		return null;
	}

	protected static List<WebElement> getAllSelectedOptions(WebElement element) {
		try {
			select = new Select(element);
			return select.getAllSelectedOptions();

		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING GET SELECTED OPTIONS");
		}
		return null;
	}

	protected static boolean isMultiple(WebElement element) {
		try {
			select = new Select(element);
			return select.isMultiple();
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING CHECK MULTIPLE OPTIONS CHECK");
		}
		return false;
	}

	protected static void jsClick(WebElement element) {
		try {
			js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", element);
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING CLICK ELEMENT");
			System.out.println(e);
		}
	}

	protected static void jsSetValue(WebElement element, String value) {
		try {
			js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].value= arguments[1];", element, value);
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING SCROLL ELEMENT");
		}
	}

	protected static void dynamicScreenShot(String fileName) {
		try {
			Date currentDate = new Date();
			String dateFile = currentDate.toString().replace(" ", "_").replace(":", "_");
			File screenShot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(screenShot,
					new File("D:\\Greens vadapalani\\GreensWorksSpace\\Maven_Project\\Screenshots\\" + dateFile + "_"
							+ fileName + ".png"));
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING DYNAMIC SCREENSHOT");

		}
	}

	protected static void validation(WebElement actual, String expected) {
		try {
			Assert.assertEquals(actual.getText(), expected);
			System.out.println(actual.getText());
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING VALIDATION");
		}
		
		
	}

	protected static void verification(String actual, String expected, String message) {
		SoftAssert softAssert = new SoftAssert();
		softAssert.assertEquals(actual, expected, message);
	}

	protected static void uploadFile(String data) {
		StringSelection ss = new StringSelection(data);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyPress(KeyEvent.VK_ENTER);

	}

	public static void extentReportStart(String location) {
		extentReports = new ExtentReports();
		file = new File(location);
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
		extentReports.attachReporter(sparkReporter);
		extentReports.setSystemInfo("OS", System.getProperty("os.name"));
		extentReports.setSystemInfo("Java Version", System.getProperty("java.version"));

	}

	public static void extentReportTearDown(String location) throws IOException {
		
			extentReports.flush();
			file = new File(location);
			Desktop.getDesktop().browse((file).toURI());
		
	}

	private static File destfile;

	protected static String takeScreenshot() {

		try {
			TakesScreenshot screenshot = (TakesScreenshot) driver;
			String timeStamp = new SimpleDateFormat("yyyMMdd_HHmmss").format(new Date());
			File scrFile = screenshot.getScreenshotAs(OutputType.FILE);
			destfile = new File("D:\\Greens vadapalani\\GreensWorksSpace\\Naukri-Framework\\Screenshot\\image" + "_" + timeStamp + ".png");
			FileHandler.copy(scrFile, destfile);
		} catch (IOException e) {
			Assert.fail("ERROR : OCCURE DURING TAKE SCREENSHOT");
			//e.printStackTrace();
		}
		System.out.println(destfile.getAbsolutePath());
		return destfile.getAbsolutePath();

	}

}
