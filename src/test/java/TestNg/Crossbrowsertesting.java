package TestNg;

import baseclass.BaseClass;
import org.testng.annotations.Test;

public class Crossbrowsertesting extends BaseClass {

    @Test
    public static void edge(){
        launchBrowser("edge");
        launchUrl("https://github.com/");
        System.out.println("Browser Id:"+ Thread.currentThread().getId());

    }
}
