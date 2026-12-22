package pageobjectmanager;


import pageobjectmodel.Cart;
import pageobjectmodel.Login;
import pageobjectmodel.PlaceOrder;
import pageobjectmodel.Purchase;
import utility.FileReaderManager;

public class PageObjectManager {


    private static Login login;
    private static PageObjectManager pageObjectManager;
    private static FileReaderManager fileReader;
    private static Cart cart;
    private static PlaceOrder placeorder;
    private static Purchase purchase;

    public static PageObjectManager getPageObjectManager() {
        if (pageObjectManager==null){
            pageObjectManager=new PageObjectManager();
        }
        return pageObjectManager;
    }

   public static Login getLogin(){
        if (login==null){
            login=new Login();
        }
        return login;
   }

    public static Cart getCart() {
        if (cart==null){
            cart=new Cart();
        }
        return cart;
    }

    public static PlaceOrder getPlaceorder() {
        if(placeorder==null){
            placeorder=new PlaceOrder();
        }
        return placeorder;
    }

    public static Purchase getPurchase() {
        if(purchase==null){
            purchase=new Purchase();
        }
        return purchase;
    }

    public static FileReaderManager getFileReader() {
        if(fileReader==null){
            fileReader=new FileReaderManager();
        }
        return fileReader;
    }

}
