package com.shopping.pages;

import com.shopping.utility.Utility;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;



public class InventoryPage extends Utility {

    private static final Logger log = LogManager.getLogger(InventoryPage.class.getName());




    public void addHighestPriceItemToCart() {
        List<WebElement> items = webElementList(By.className("inventory_item"));

        WebElement highestItem = null;
        double highestPrice = 0.0;

        for (WebElement item : items) {
            String priceText = item.findElement(By.className("inventory_item_price")).getText().replace("$", "");
            double price = Double.parseDouble(priceText);

            if (price > highestPrice) {
                highestPrice = price;
                highestItem = item;
            }
        }

        if (highestItem != null) {
            highestItem.findElement(By.xpath(".//button[contains(text(),'Add to cart')]")).click();
        } else {
            throw new RuntimeException("No products found!");
        }
    }

    public void openCart() {
        clickOnElement(By.className("shopping_cart_link"));
    }

}
