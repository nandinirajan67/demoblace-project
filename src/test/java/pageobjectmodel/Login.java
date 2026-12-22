package pageobjectmodel;

import baseclass.BaseClass;
import interfaceelements.LoginInterfaceElements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import pageobjectmanager.PageObjectManager;

import java.io.IOException;


public class Login extends BaseClass implements LoginInterfaceElements {
    @FindBy(xpath= login_xpath )
    private static WebElement login;

    @FindBy(xpath =username_xpath)
    private static WebElement username;

    @FindBy(xpath= password_xpath)
    private static WebElement password;
    @FindBy(xpath = signin_xpath)
    private static WebElement signin;
    @FindBy(id=title_id)
    private static WebElement title;

public Login(){
    PageFactory.initElements(driver,this);
}
    public  void login() throws InterruptedException , IOException {

        clickOnElement(login);
        Thread.sleep(5000);
        passInput(username,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
        passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
        clickOnElement(signin);
        takeScreenshot("login");
        Thread.sleep(4000);
       getText(title);
//       System.out.println("login page has been updated with single line");






    }

}
