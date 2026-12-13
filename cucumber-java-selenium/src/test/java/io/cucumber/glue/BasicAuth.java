/**
 * Glue Codes for Basic Auth Page
 * Created 12.12.2026
 * jkok
 */
package io.cucumber.glue;

import io.cucumber.core.Constant;
import io.cucumber.core.DriverManager;
import io.cucumber.core.utils.CacheUtils;
import io.cucumber.core.utils.ReportHelper;
import io.cucumber.java.en.Then;
import io.cucumber.pages.BasicAuthPage;
import io.cucumber.pages.CommonPages;

public class BasicAuth {
	CommonPages commonPages = new CommonPages();
	BasicAuthPage  basicAuthPage = new BasicAuthPage();

	@Then("^Congratulations should be displayed$")
	public void congratulations_should_be_displayed() {
		String example = String.valueOf(CacheUtils.getCache(Constant.EXAMPLELINKNAME));

		if (example == null) {
			ReportHelper.logFail("Example link name not found from cache [Constant.EXAMPLELINKNAME]");
		}

		if (!(example == null) && example.toLowerCase().contains("basic auth")) {

			// Verify that login is successful by checking the title is displayed
			if (commonPages.common_PageTitle.isDisplayedBool()) {
				ReportHelper.logPass("Logged in successfully");

				String basicAuthTitleText = commonPages.common_PageTitle.getText().trim();
				String basicAuthDescriptionText = basicAuthPage.basicAuthDescription.getText().trim();

				// Text Title Verification
				if (basicAuthTitleText.equals("Basic Auth")) {
                    ReportHelper.logPass("Basic Auth title found and correct: " + basicAuthTitleText);

				} else {
					ReportHelper.logFail("Basic Auth title does not match expected title 'Basic Auth': " + basicAuthTitleText);
					commonPages.common_PageTitle.highlightElement("red");
				}

				// Text Description Verification
				if (basicAuthDescriptionText.equals("Congratulations! You must have the proper credentials.")) {
					ReportHelper.logPass("Basic Auth description found and correct: " + basicAuthDescriptionText);

				} else {
					ReportHelper.logFail("Basic Auth description does not match expected description 'Congratulations! You must have the proper credentials.': " + basicAuthDescriptionText);
					basicAuthPage.basicAuthDescription.highlightElement("red");
				}

				ReportHelper.takeScreenShot(DriverManager.getDriver(), "Logged in successfully");
			}
		} else {
			ReportHelper.logFail(example + " Not supported");
			ReportHelper.takeScreenShot(DriverManager.getDriver(),"[FAILED] '" + example + "' not supported");
		}
	}
}
