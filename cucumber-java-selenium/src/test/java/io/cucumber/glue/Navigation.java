package io.cucumber.glue;

import io.cucumber.core.Constant;
import io.cucumber.core.utils.ReportHelper;
import io.cucumber.java.en.Given;
import io.cucumber.core.Context;
import io.cucumber.core.DriverManager;
import io.cucumber.pages.Home;
import io.cucumber.core.utils.CacheUtils;

public class Navigation extends Context {

  public Navigation(DriverManager driverManager) {
    super(driverManager);
  }

  private Home homeElements;

  @Given("^the page under test is '(.+)'$")
  public void navToPage(String url) {
    DriverManager.getDriver().get(url);
    ReportHelper.logText("Navigating to page: " + url);

    homeElements = new Home(DriverManager.getDriver());
  }

  @Given("^the '(.+)' example is opened$")
  public void openPage(String example) {
    // Fallback in case this step runs without the navToPage() first
//    if (homeElements == null) {
//      homeElements = new Home(DriverManager.getDriver());
//    }

    ReportHelper.logText("Opening example: " + example);

    // Ensure that the example is displayed before clicking
    String exampleName;

    if (homeElements.exampleTitleLinkName(example).isDisplayedBool()) {
      exampleName = homeElements.exampleTitleLinkName(example).getText();
      ReportHelper.logPass("Expected Example is displayed: " + exampleName);

    } else {
      ReportHelper.logFail("Example is not displayed");
      ReportHelper.takeScreenShot(getDriver(),"[FAILED] " + example +" is not displayed");
    }

    // Click the example hyperlink
    homeElements.exampleTitleLink(example).click();
    ReportHelper.logText("Clicked hyperlink: " + example);

    // Ensure that the example's page is truly opened by checking the current url
    String currentURL = DriverManager.getDriver().getCurrentUrl().toLowerCase();
    if (example.equalsIgnoreCase("basic auth") && currentURL.contains("basic_auth")) {
      ReportHelper.logPass("Basic Auth example accessed");
      ReportHelper.takeScreenShot(getDriver(), "[PASSED] 'Basic Auth' example accessed");

      // Storing the example into a constant as a cache to some extent,
      // to be able to be called or used in another step on another file during run
      CacheUtils.setCache(Constant.EXAMPLELINKNAME, example);

    } else if (example.equalsIgnoreCase("basic auth") && !currentURL.contains("basic_auth")) {
      ReportHelper.logFail("'Basic Auth' was not accessed. Current URL: " + currentURL);
      ReportHelper.takeScreenShot(getDriver(), "[FAILED] 'Basic Auth' not accessed");

    } else if (example.equalsIgnoreCase("sortable data tables") && currentURL.contains("tables")) {
      ReportHelper.logPass("Sortable Data Tables example accessed");
      ReportHelper.takeScreenShot(getDriver(), "[PASSED] 'Sortable Data Tables' example accessed");

      // Storing the example into a constant as a cache to some extent,
      // to be able to be called or used in another step on another file during run
      CacheUtils.setCache(Constant.EXAMPLELINKNAME, example);

    } else if (example.equalsIgnoreCase("sortable data tables") && !currentURL.contains("tables")) {
      ReportHelper.logFail("'Sortable Data Tables' was not accessed. Current URL: " + currentURL);
      ReportHelper.takeScreenShot(getDriver(), "[FAILED] 'Sortable Data Tables' not accessed");

    } else {
      ReportHelper.logFail("'" + example + "' is not supported. Current URL: " + currentURL);
      ReportHelper.takeScreenShot(getDriver(), "[FAILED] '" + example + "' is not supported");
    }
  }


}