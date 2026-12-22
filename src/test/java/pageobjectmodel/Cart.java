package pageobjectmodel;

import baseclass.BaseClass;
import interfaceelements.CartInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;

public class Cart extends BaseClass implements CartInterfaceElements {



    @FindBy(xpath=cart_xpath)
    private static WebElement cartt;

    @FindBy(xpath = place_xpath)
    private static WebElement placeorder;


    public Cart(){
        PageFactory.initElements(driver,this);
    }
    public  void cart() throws InterruptedException, IOException {
        Thread.sleep(6000);
        clickOnElement(cartt);
        clickOnElement(placeorder);
        takeScreenshot("cart");

    }
}

