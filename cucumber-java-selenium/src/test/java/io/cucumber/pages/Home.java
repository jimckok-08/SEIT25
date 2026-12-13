package io.cucumber.pages;

import io.cucumber.core.utils.Element;
import io.cucumber.core.utils.ReportHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;

public class Home extends Page {

  public Home(ChromeDriver driver) {
    super(driver);
  }

  public void logPageTitle() {
    ReportHelper.logText("Homepage title is : " + getTitle().getText());
  }

  @FindBy(css = "h1")
  private WebElement title;

  public WebElement getTitle() {
    return title;
  }

  public Element exampleTitleLinkName(String exampleTitle) {
    return new Element("Example Title '" + exampleTitle + "'", By.xpath("//li[contains(@title,'" + exampleTitle + "')]"));
  }

  public Element exampleTitleLink(String exampleTitle) {
    return new Element("Example Title '" + exampleTitle + "' link", By.xpath("//li[contains(@title,'" + exampleTitle + "')]/a"));
  }
}
