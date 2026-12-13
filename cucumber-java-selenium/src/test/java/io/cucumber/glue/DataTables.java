/**
 * Glue Codes for Data Tables Page
 * Created 12.13.2026
 * jkok
 */
package io.cucumber.glue;

import io.cucumber.core.Constant;
import io.cucumber.core.DriverManager;
import io.cucumber.core.utils.CacheUtils;
import io.cucumber.core.utils.ReportHelper;
import io.cucumber.java.en.Then;
import io.cucumber.pages.CommonPages;
import io.cucumber.pages.DataTablesPage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import java.util.List;

public class DataTables {
	CommonPages commonPages = new CommonPages();
	DataTablesPage dtPage = new DataTablesPage();

	@Then("^I verify '(.+)' table shows the correct results (.+), (.+), (.+), (.+), (.+)$")
	public void verifyTableShowsCorrectResults (String exampleSection, String lastName, String firstName, String email, String due, String website) {
        exampleSection = exampleSection.trim();
		lastName = lastName.trim();
		firstName = firstName.trim();
		email = email.trim();
		due = due.trim();
		website = website.trim();

		String example = String.valueOf(CacheUtils.getCache(Constant.EXAMPLELINKNAME));
		JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();

		if (example == null) {
			ReportHelper.logFail("Example Link Name not found from cache [Constant.EXAMPLELINKNAME]");
		}

		if (!(example == null) && example.toLowerCase().contains("sortable data tables")) {
			if(commonPages.common_PageTitle.getText().equalsIgnoreCase("data tables")) {
				ReportHelper.logPass("'" + commonPages.common_PageTitle.getText() + "' Page Title found");
			}

			// Verify 'Example 1' page section
			if (dtPage.dataTableSectionTitle(exampleSection).getText().equalsIgnoreCase(exampleSection)) {
				ReportHelper.logPass("'" + exampleSection + "' Section Title found");
			}

			// Verify the Table Headers and values
			// Verify column headers value
			List<WebElement> tableHeaders = DriverManager.getDriver().findElements(By.xpath("//*[@id='table1']/thead/tr/th"));

			for (WebElement tableHeader:tableHeaders) {
				WebElement tableHeaderName =  tableHeader.findElement(By.xpath("./span"));
				String tableHeaderString = tableHeaderName.getText().trim();
				switch (tableHeaderString.toLowerCase()) {
					case "last name":
						ReportHelper.logPass(exampleSection + " Table Header Present: " + tableHeaderString);
						js.executeScript("arguments[0].style.border='3px solid green'", tableHeader);
						break;
					case "email":
						ReportHelper.logPass(exampleSection + " Table Header Present: " + tableHeaderString);
						js.executeScript("arguments[0].style.border='3px solid green'", tableHeader);
						break;
					case "first name":
						ReportHelper.logPass(exampleSection + " Table Header Present: " + tableHeaderString);
						js.executeScript("arguments[0].style.border='3px solid green'", tableHeader);
						break;
					case "due":
						ReportHelper.logPass(exampleSection + " Table Header Present: " + tableHeaderString);
						js.executeScript("arguments[0].style.border='3px solid green'", tableHeader);
						break;
					case "web site":
						ReportHelper.logPass(exampleSection + " Table Header Present: " + tableHeaderString);
						js.executeScript("arguments[0].style.border='3px solid green'", tableHeader);
						break;
					default:
						ReportHelper.logText(exampleSection + " Additional Table Header Present: " + tableHeaderString);
						js.executeScript("arguments[0].style.border='3px solid yellow'", tableHeader);
						break;
				}
			}
			// Verify the row
			List<WebElement> tableValueRows = DriverManager.getDriver().findElements(By.xpath("//*[@id='table1']/tbody/tr"));
			int totalRows = tableValueRows.size();

			// Loop through the rows
			boolean found = false;

			for (int i = 0; i < totalRows; i++) {
				int currentRow = i + 1;
				WebElement tableRow = tableValueRows.get(i);
				List<WebElement> tableCells = tableRow.findElements(By.xpath("./td"));

				if (!tableCells.isEmpty()) {
					for (WebElement tableCell:tableCells) {
						if (tableCell.getText().trim().equalsIgnoreCase(firstName)) {
							found = true;
							ReportHelper.logPass("Row " + currentRow + ": Verified expected First Name found: " + tableCell.getText());
							js.executeScript("arguments[0].style.border='3px solid green'", tableCell);
						}

						else if (tableCell.getText().trim().equalsIgnoreCase(lastName)) {
							found = true;
							ReportHelper.logPass("Row " + currentRow + ": Verified expected Last Name found: " + tableCell.getText());
							js.executeScript("arguments[0].style.border='3px solid green'", tableCell);
						}

						else if (tableCell.getText().trim().equalsIgnoreCase(email)) {
							ReportHelper.logPass("Row " + currentRow + ": Verified expected Email found: " + tableCell.getText());
							js.executeScript("arguments[0].style.border='3px solid green'", tableCell);
						}

						else if (tableCell.getText().trim().equalsIgnoreCase(due)) {
							found = true;
							ReportHelper.logPass("Row " + currentRow + ": Verified expected Due found: " + tableCell.getText());
							js.executeScript("arguments[0].style.border='3px solid green'", tableCell);
						}

						else if (tableCell.getText().trim().equalsIgnoreCase(website)) {
							found = true;
							ReportHelper.logPass("Row " + currentRow + ": Verified expected Web Site found: " + tableCell.getText());
							js.executeScript("arguments[0].style.border='3px solid green'", tableCell);
						}

						if (!found) {
							break;
						}
					}
				}

				if (found || i == totalRows - 1) {
					break;
				}
			}

			if (!found){
				ReportHelper.logFail("Exhausted all rows. Data Value not found: " + firstName + " " + lastName + " " + email + " " + due + " " + website);
				ReportHelper.takeScreenShot(DriverManager.getDriver(),"Exhausted all rows. Data Value not found: " + firstName + " " + lastName + " " + email + " " + due + " " + website);
			}

		} else {
			ReportHelper.logFail(example + " Not supported");
			ReportHelper.takeScreenShot(DriverManager.getDriver(),"[FAILED] '" + example + "' not supported");
		}


	}
}
