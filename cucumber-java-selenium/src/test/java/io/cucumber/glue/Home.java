package io.cucumber.glue;

import io.cucumber.core.utils.FileUtils;
import io.cucumber.core.utils.ReportHelper;
import io.cucumber.core.Context;
import io.cucumber.core.DriverManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.pages.Page;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Home extends Context {

  public Home(DriverManager driverManager) {
    super(driverManager);
  }

  Page page = new Page(DriverManager.getDriver());
  io.cucumber.pages.Home homeElements = new io.cucumber.pages.Home(DriverManager.getDriver());

  @When("^the example Home Page is loaded$")
  public void exampleHomePageLoadedStep() {
    page.waitForPageLoad();
    ReportHelper.logText("Example Home Page is loaded");
  }

  @Then("^I verify that Available Example from file (.+) are displayed$")
  public void iVerifyAvailableExampleIsDisplayed(String fileName) throws IOException {
    List<String> expectedExamplesFromFile = FileUtils.readFile(fileName);
    List<String> missedLines = new ArrayList<>();

    String pageText;

    for (String expectedExample : expectedExamplesFromFile) {

      if (homeElements.exampleTitleLinkName(expectedExample).isDisplayedBool()) {
        pageText = homeElements.exampleTitleLinkName(expectedExample).getText();

        homeElements.exampleTitleLinkName(expectedExample).highlightElement("green");
        ReportHelper.logPass("Expected Example found: " + pageText);

      } else {
        missedLines.add(expectedExample);
      }
    }

    if (!missedLines.isEmpty()) {
      ReportHelper.logFail("The following lines are not found in the website: " + missedLines);
    }

    ReportHelper.takeScreenShot(getDriver(),"Screenshot of Highlighted Elements");
    getDriver().navigate().refresh();
    ReportHelper.logText("Refreshed page");
  }


}