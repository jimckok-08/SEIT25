package io.cucumber.core.utils;

import io.cucumber.core.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static io.cucumber.core.utils.ReportHelper.*;

public class Element {
	private final By by;
	private WebElement element;
	private final String name;

	private WebDriver getDriver() {
		return DriverManager.getDriver();
	}

	private JavascriptExecutor getJSExecutor() {
		return (JavascriptExecutor) getDriver();
	}

	public Element(String name, By by) {
		this.by = by;
		this.name = name;
	}

	public void wait(int n){
		try {
			Thread.sleep(Duration.ofSeconds(n));
		} catch (InterruptedException e) {
			throw new RuntimeException(e);
		}
	}

	public void click() {
		try {
			WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(3));
			element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));

			if (element != null) {
				element.click();
			}
			logText("[" + name + "] Clicked element.");
		} catch (NullPointerException e1){
			logText("Unable to find element to be clicked [" + name + "] " + e1.getMessage());
		} catch (Exception e) {
			logText("Unable to click element [" + name + "] " + e.getMessage());
		}
	}

	public String getText() {
		try {
			WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(3));
			element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));

			if (element != null) {
				return element.getText();
			}
		} catch (NoSuchElementException e) {
			logText("Unable to locate element [" + name + "] " + e.getMessage());
			return null;
		} catch (Exception e) {
			logText("[" + name + "] Failed to get element's text:" + e.getMessage());
			return null;
		}

		return null;
	}

	public void isDisplayed() {
		try {
			WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(3));
			element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));

			if (element != null && element.isDisplayed()) {
				logText("[" + name + "] Displayed element.");
			}
		} catch (NoSuchElementException e) {
			logText("Unable to locate element [" + name + "] " + e.getMessage());

		} catch (Exception e) {
			logText("[" + name + "] Failed to find element: " + e.getMessage());
		}
	}

	public boolean isDisplayedBool() {
		try {
			WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(3));
			element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));

			if (element != null) {
				return element.isDisplayed();
			}
		} catch (NoSuchElementException e) {
			logText("Unable to locate element [" + name + "] " + e.getMessage());
			return false;

		} catch (Exception e) {
			return false;
		}

		return false;
	}


	public void highlightElement(String color) {
		WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(3));
		element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));

		try{
			if (element != null && element.isDisplayed()) {
				getJSExecutor().executeScript("arguments[0].style.border='4px solid " + color + "'", element);
				getJSExecutor().executeScript("arguments[0].scrollIntoView(true);", element);
				logText("[" + name + "] Highlighted element.");

				wait(1);
			}
		} catch (NoSuchElementException e) {
			logText("Unable to locate element [" + name + "] " + e.getMessage());
		}
	}

	public void removeHighlightedElement() {
		try {
			WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(3));
			element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));

			if (element != null && element.isDisplayed()) {
				getJSExecutor().executeScript("arguments[0].style.border='none'", element);
				logText("[" + name + "] Removed highlight from element.");
				wait(1);
			}
		} catch (NoSuchElementException e) {
			logText("Unable to locate element [" + name + "] " + e.getMessage());
		}
	}
}
