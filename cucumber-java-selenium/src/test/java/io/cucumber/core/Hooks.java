package io.cucumber.core;

import io.cucumber.core.utils.ScenarioContext;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;
import java.util.logging.Level;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;

public class Hooks extends Context {

  public Hooks(DriverManager driverManager) {
    super(driverManager);
  }

  @Before()
  public void before() {
    String browser = System.getProperty("browser", "chrome").toLowerCase();

    ChromeOptions options = new ChromeOptions();
    LoggingPreferences logPrefs = new LoggingPreferences();
    logPrefs.enable(LogType.BROWSER, Level.ALL);

    if (browser.equals("headless chrome") || browser.equals("chrome-headless") || browser.equals("headless")) {
      options.addArguments("--headless=new");
      options.addArguments("--window-size=1920,1080");
    }

    options.addArguments("start-maximized");
    options.setCapability(ChromeOptions.LOGGING_PREFS, logPrefs);
    driverManager.setDriver(new ChromeDriver(options));
    System.out.println("Made driver");
  }

  /*
    jkok 12.12.2026
    Added a new @Before function to set the Scenario name to be used in cucumber report enhancement.
   */
  @Before()
  public void beforeScenario(Scenario scenario) {
    ScenarioContext.setScenario(scenario);
  }

  @BeforeStep
  public void beforeStep() {
    System.out.println("Starting step..............................");
  }

  @AfterStep
  public void afterStep(Scenario scenario) {
    byte[] screenshot = getDriver().getScreenshotAs(OutputType.BYTES);
    scenario.attach(screenshot, "image/png", "A Nice Screenshot.");
    ScenarioContext.verifyAll();
    System.out.println("End of step................................");
  }

  @After
  public void after() {
    ScenarioContext.clearScenario(); // jkok 12.12.2026 - Added to clear the scenario after running.

    getDriver().quit();
    System.out.println("Quit driver");
  }

}
