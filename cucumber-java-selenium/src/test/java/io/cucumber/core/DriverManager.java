package io.cucumber.core;

import java.util.HashMap;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverManager {

  //Used as a stash for any data that needs shared across steps
  final HashMap<String, Object> stash;

  private static ChromeDriver driver;

  public DriverManager() {
    this.stash = new HashMap<>();
  }

  public static ChromeDriver getDriver() {
    return driver;
  }

  public void setDriver(ChromeDriver driver) {
    DriverManager.driver = driver;
  }
}