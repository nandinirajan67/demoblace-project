package interfaceelements;

public interface PlaceOrderInterfaceElements {

    String name_xpath="//input[@id='name']";
    String country_xpath="//input[@id='country']";
    String city_xpath="//input[@id='city']";
    String card_xpath="//input[@id='card']";
    String month_xpath="//input[@id='month']";
    String year_xpath="//input[@id='year']";
   String purchase_xpath="//button[text()='Purchase']";
   String message_xpath="//p[@class='lead text-muted ']";
    String ok_xpath="//button[text()='OK']";
    String logout_xpath="//a[text()='Log out']";
}
