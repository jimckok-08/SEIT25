package io.cucumber.pages;

import io.cucumber.core.utils.Element;
import org.openqa.selenium.By;

public class DataTablesPage {
	public Element dataTableSectionTitle (String sectionTitle) { return new Element("Data Table Page Section Title '" + sectionTitle + "'",
			By.xpath("//div[@class='example']//h4[contains(text(),'" + sectionTitle + "')]"));
	}


}
