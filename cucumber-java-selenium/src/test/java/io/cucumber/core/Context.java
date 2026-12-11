package io.cucumber.core;

import java.util.HashMap;
import org.openqa.selenium.chrome.ChromeDriver;

public class Context {

  protected DriverManager driverManager;

  public Context(DriverManager driverManager) {
    this.driverManager = driverManager;
  }

  public ChromeDriver getDriver() {
    return driverManager.getDriver();
  }

  public HashMap<String, Object> getTestStash() {
    return driverManager.stash;
  }

  public <T> void stash(String key, T value) {
    System.out.println("Stashing : " + key);
    driverManager.stash.put(key, value);
  }
}