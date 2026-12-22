package pageobjectmodel;

import baseclass.BaseClass;
import interfaceelements.CartInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart extends BaseClass implements CartInterfaceElements {



    @FindBy(xpath=cart_xpath)
    private static WebElement cartt;

    @FindBy(xpath = place_xpath)
    private static WebElement placeorder;


    public Cart(){
        PageFactory.initElements(driver,this);
    }
    public static void cart() throws InterruptedException {
        Thread.sleep(6000);
        clickOnElement(cartt);
        clickOnElement(placeorder);

    }
}

