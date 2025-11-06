package com.shopping.steps;


import com.shopping.propertyreader.PropertyReader;
import com.shopping.utility.Utility;
import io.cucumber.java.After;
import io.cucumber.java.Before;


public class Hooks extends Utility {

    @Before
    public void setUp(){
        selectBrowser( PropertyReader.getInstance().getProperty("browser"));
    }


  @After
    public void tearDown(){
        closeBrowser();
    }

}
