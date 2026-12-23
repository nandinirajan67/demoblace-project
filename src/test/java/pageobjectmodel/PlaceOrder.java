package pageobjectmodel;

import baseclass.BaseClass;
import interfaceelements.PlaceOrderInterfaceElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pageobjectmanager.PageObjectManager;

import java.io.IOException;

public class PlaceOrder extends BaseClass implements PlaceOrderInterfaceElements {

         @FindBy(xpath=name_xpath)
        private static WebElement name;
        @FindBy(xpath = country_xpath)
        private static WebElement country;
        @FindBy(xpath = city_xpath)
        private static WebElement city;
        @FindBy(xpath = card_xpath)
        private static WebElement card;
        @FindBy(xpath = month_xpath)
        private static WebElement month;
        @FindBy(xpath = year_xpath)
        private static WebElement year;
        @FindBy(xpath= purchase_xpath)
        private static WebElement purchase;
        @FindBy(xpath = message_xpath)
        private static WebElement message;
        @FindBy(xpath = ok_xpath)
        private static WebElement ok;
        @FindBy(xpath = logout_xpath)
        private static WebElement logout;

        public PlaceOrder(){
            PageFactory.initElements(driver,this);
        }
        public  void placeOrder() throws InterruptedException, IOException {
            clickOnElement(name);
            passInput(name, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("name"));
            Thread.sleep(4000);
            passInput(country, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("country"));
            clickOnElement(country);
            Thread.sleep(4000);
            passInput(city, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("city"));
            clickOnElement(city);
            Thread.sleep(4000);
            clickOnElement(card);
            passInput(card, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("card"));
            clickOnElement(month);
            passInput(month, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("month"));
            clickOnElement(year);
            passInput(year, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("year"));
            clickOnElement(purchase);
            Thread.sleep(2000);
            getText(message);
            takeScreenshot("placeOrder");
            clickOnElement(ok);
            Thread.sleep(4000);
            clickOnElement(logout);
            close();
        }
    }
