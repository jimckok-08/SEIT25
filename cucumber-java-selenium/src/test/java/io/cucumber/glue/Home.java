package io.cucumber.glue;

import io.cucumber.core.utils.FileUtils;
import io.cucumber.core.utils.ReportHelper;
import io.cucumber.java.en.Given;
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

  @Given("^an example Home Page step$")
  public void exampleHomePageStep() {
    System.out.println("printing shared stash :" + getTestStash().toString());
  }

  @When("^the example Home Page is loaded$")
  public void exampleHomePageLoadedStep() {
    page.waitForPageLoad();
    ReportHelper.logText("Example Home Page is loaded");
  }

  @Then("^I verify that Available Example from file (.+) are displayed$")
  public void iVerifyAvailableExampleIsDisplayed(String fileName) throws IOException {
    List<String> expectedExamplesFromFile = FileUtils.readFile(fileName);
    List<String> missedLines = new ArrayList<>();

    String pageText = "";

    for (String expectedExample : expectedExamplesFromFile) {

      if (homeElements.exampleTitleLink(expectedExample).isDisplayedBool()) {
        pageText = homeElements.exampleTitleLink(expectedExample).getText();

        homeElements.exampleTitleLink(expectedExample).highlightElement("green");
        ReportHelper.logText("[PASSED] Expected Example found: " + pageText);

      } else {
        missedLines.add(expectedExample);
      }
    }

    if (!missedLines.isEmpty()) {
      ReportHelper.logText("[FAILED] The following lines are not found in the website: " + missedLines.toString());
    }

    ReportHelper.takeScreenShot(getDriver(),"Screenshot of Highlighted Elements");
    getDriver().navigate().refresh();
    ReportHelper.logText("Refreshed page");
  }


}