/**
 * Glue Codes for Logging in
 * Created 12.12.2026
 * jkok
 */
package io.cucumber.glue;

import io.cucumber.core.Constant;
import io.cucumber.core.DriverManager;
import io.cucumber.core.utils.CacheUtils;
import io.cucumber.core.utils.FileUtils;
import io.cucumber.core.utils.ReportHelper;
import io.cucumber.java.en.When;
import org.openqa.selenium.chromium.ChromiumDriver;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class Login {

    @When("^valid credentials are supplied$")
	public void valid_credentials_are_supplied() {

		// Load username and password from credentials.properties
	    String example = String.valueOf(CacheUtils.getCache(Constant.EXAMPLELINKNAME));
	    String username = FileUtils.getCredentialUserName(example);
	    String password = FileUtils.getCredentialPassword(example);

		// Encode credentials to Base64 (so the Authorization cdp command supports it)
	    String rawAuth = username + ":" + password;
		String encodeAuth = Base64.getEncoder().encodeToString(rawAuth.getBytes(StandardCharsets.UTF_8));

		// Cast ChromiumDriver
	    ChromiumDriver chromiumDriver = (ChromiumDriver) DriverManager.getDriver();
		chromiumDriver.executeCdpCommand("Network.enable", Collections.emptyMap());
		Map<String, Object> headers = Collections.singletonMap("Authorization", "Basic " + encodeAuth);
		chromiumDriver.executeCdpCommand("Network.setExtraHTTPHeaders", Collections.singletonMap("headers", headers));

		if (example == null) {
			ReportHelper.logFail("Example link name not found from cache");
		}

	    if (!(example==null) && example.toLowerCase().contains("basic auth")) {
		  ReportHelper.logText("Supplied username '" + username + "' and password '" + password + "' for '" + example + "'");

		  DriverManager.getDriver().navigate().refresh();

		} else {
		    ReportHelper.logFail("Was not able to login for '" + example + "' using username '" + username + "' and password '" + password + "'");
		    ReportHelper.takeScreenShot(DriverManager.getDriver(),"[FAILED] Not able to login");
	    }
    }
}
