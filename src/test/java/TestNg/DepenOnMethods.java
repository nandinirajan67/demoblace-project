package TestNg;

import org.testng.annotations.Test;

public class DepenOnMethods {

    @Test
    public static void oneplus() {
        System.out.println("oneplus");
    }

    @Test(dependsOnMethods = {"oneplus","realme"})
    public static void redmi() {
        System.out.println("redmi");
    }

    @Test
    public static void realme(){
        System.out.println("realme");
    }
}
