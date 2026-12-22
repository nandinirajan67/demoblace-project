package pageobjectmodel;

import baseclass.BaseClass;
import interfaceelements.PurchaseInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Purchase extends BaseClass implements PurchaseInterfaceElements {
    @FindBy(xpath = text_xpath)
    private static WebElement nexus6;

    @FindBy(xpath = add_to_cart_xpath)
    private static WebElement addtocart;

    public Purchase(){
        PageFactory.initElements(driver,this);
    }
    public static void purchase() throws InterruptedException {

        Thread.sleep(4000);
        clickOnElement(nexus6);
        Thread.sleep(4000);
        clickOnElement(addtocart);
        Thread.sleep(4000);
        alertAction("accept");



    }

}


