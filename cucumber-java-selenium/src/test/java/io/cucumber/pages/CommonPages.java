package io.cucumber.pages;

import io.cucumber.core.utils.Element;
import org.openqa.selenium.By;

public class CommonPages {
	public Element common_PageTitle = new Element("Page Title", By.xpath("//div[@class='example']//h3"));
}
