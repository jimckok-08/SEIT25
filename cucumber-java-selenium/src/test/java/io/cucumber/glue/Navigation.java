package io.cucumber.glue;

import io.cucumber.core.utils.ReportHelper;
import io.cucumber.java.en.Given;
import io.cucumber.core.Context;
import io.cucumber.core.DriverManager;

public class Navigation extends Context {

  public Navigation(DriverManager driverManager) {
    super(driverManager);
  }

  @Given("^the page under test is '(.+)'$")
  public void navToPage(String url) {
    DriverManager.getDriver().get(url);
    ReportHelper.logText("Navigating to page: " + url);
  }
}