package TestNg;

import baseclass.BaseClass;
import org.testng.annotations.Test;



public class InvocationCount extends BaseClass {

    @Test(invocationCount = 5)
    public static void hardhne(){
        System.out.println("Hardhni");
    }

    @Test(invocationCount = 4)
    public static void edge(){
        launchBrowser("edge");
        launchUrl("https://github.com/");
        System.out.println("Browser Id:"+ Thread.currentThread().getId());

    }
}
