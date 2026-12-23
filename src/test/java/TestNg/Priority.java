package TestNg;

import baseclass.BaseClass;
import org.testng.annotations.Test;

public class Priority extends BaseClass {

    @Test(priority = 2)
    public static void edge() {
        launchBrowser("edge");
        launchUrl("https://github.com/");
        close();
        System.out.println("Browser Id:" + Thread.currentThread().getId());
    }
        @Test(priority = -1)
        public static void chrome() {
            launchBrowser("edge");
            launchUrl("https://www.facebook.com/");
            System.out.println("Browser Id:" + Thread.currentThread().getId());
            close();
        }
        @Test(priority = 1)
        public static void firefox() {
        launchBrowser("edge");
        launchUrl("https://www.demoblaze.com/");
        close();
        System.out.println("Browser Id:" + Thread.currentThread().getId());

    }}