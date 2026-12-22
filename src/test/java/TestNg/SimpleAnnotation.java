package TestNg;


import org.junit.BeforeClass;
import org.testng.annotations.*;

public class SimpleAnnotation {

@BeforeSuite
public static void propertySetting()
{
    System.out.println("Property setting");
}
    @BeforeTest
    public static void launchBrowser(){
        System.out.println("Browser launched");
    }
    @BeforeClass
    public static void url(){
        System.out.println("url launched");
    }
    @BeforeMethod
    public static void login(){
        System.out.println("login");
    }
    @Test
    public static void women(){
        System.out.println("women");
    }
//    ignoretest
    @Ignore
    @Test
    public static void  kids(){
        System.out.println("kids");
    }
    @Test
    public static void men(){
        System.out.println("men");
    }
    @AfterMethod
    public static void logout(){
        System.out.println("logout");
    }
}
