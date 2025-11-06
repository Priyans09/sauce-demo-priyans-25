package com.shopping.utility;

import com.shopping.browserfactory.ManageBrowser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;


public class Utility extends ManageBrowser {


    public void clickOnElement(By by) {
        WebElement element = driver.findElement ( by );
        element.click ();
    }

    public void clickOnElement(WebElement element) {
        element.click ();
    }

    /**
     * This method will send text on element
     */
    public void sendTextToElement(By by, String text) {
        driver.findElement(by).sendKeys(text);
    }

    public void sendTextToElement(WebElement element, String str) {
        element.sendKeys(str);
    }

    /**
     * This method will return list of web elements
     */
    public List<WebElement> webElementList(By by) {
        return driver.findElements ( by );
    }

}






