package io.cucumber.pages;

import io.appium.java_client.support.FindBy;
import io.cucumber.core.utils.Element;
import io.cucumber.core.utils.ReportHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Home extends Page {

  public Home(ChromeDriver driver) {
    super(driver);
    System.out.println("Homepage title is : " + getTitle().getText());
  }

  @FindBy(css = "h1")
  private WebElement title;

  public WebElement getTitle() {
    return title;
  }

  public void refresh() {
    driver.navigate().refresh();
    ReportHelper.logText("Refreshed page");
  }

  public Element exampleTitleLink(String exampleTitle) {
    return new Element("Example Title '" + exampleTitle + "'", By.xpath("//li[contains(@title,'" + exampleTitle + "')]"));
  }
}
