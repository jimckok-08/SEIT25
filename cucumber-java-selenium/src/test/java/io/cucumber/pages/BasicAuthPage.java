package io.cucumber.pages;

import io.cucumber.core.utils.Element;
import org.openqa.selenium.By;

public class BasicAuthPage {
    public Element basicAuthDescription = new Element("Basic Auth Description", By.xpath("//div[@class='example']//p"));
}
