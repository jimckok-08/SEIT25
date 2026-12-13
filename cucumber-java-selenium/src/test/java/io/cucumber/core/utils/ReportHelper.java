/**
 *  Created this new java function ReportHelper in order to help in enhancements on cucumber reporting.
 *   Functions include renaming the scenario, enabling text logs in the report, screenshots at mid-test.
 * <p>
 *   jkok - 12.12.2026
 */

package io.cucumber.core.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ReportHelper {

	public static void logText(String message){
		ScenarioContext.log(message);
	}

	public static void logPass(String message){
		ScenarioContext.logPass(message);
	}

	public static void logFail(String message){
		ScenarioContext.logFail(message);
	}

	public static void takeScreenShot(WebDriver driver, String screenshotName){
		byte[] screenShot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
		ScenarioContext.getScenario().attach(screenShot, "image/png", screenshotName);

		logText("Screenshot taken: " + screenshotName);
	}
}
