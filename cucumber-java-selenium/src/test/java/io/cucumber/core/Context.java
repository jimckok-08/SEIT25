package io.cucumber.core;

import java.util.HashMap;
import org.openqa.selenium.chrome.ChromeDriver;

public class Context {

  protected DriverManager driverManager;

  public Context(DriverManager driverManager) {
    this.driverManager = driverManager;
  }

  public ChromeDriver getDriver() {
    return DriverManager.getDriver();
  }

  public HashMap<String, Object> getTestStash() {
    return driverManager.stash;
  }

}