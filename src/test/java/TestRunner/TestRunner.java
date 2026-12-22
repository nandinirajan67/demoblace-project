package TestRunner;

import baseclass.BaseClass;
import pageobjectmanager.PageObjectManager;


public class TestRunner extends BaseClass {

    public static void main(String[] args) throws InterruptedException {

        launchBrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
        launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));
        PageObjectManager.getPageObjectManager().getLogin().login();
        Thread.sleep(4000);
        PageObjectManager.getPageObjectManager().getPurchase().purchase();
        PageObjectManager.getPageObjectManager().getCart().cart();
        PageObjectManager.getPageObjectManager().getPlaceorder().placeOrder();

    }}
