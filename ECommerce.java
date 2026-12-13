/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package e.commerce;

/**
 *
 * @author SeifA
 */
public class ECommerce {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        ECommerceSystem system = new ECommerceSystem();
        
        AdminActions admin = system;
        ShopActions customer = system;
        
        System.out.println("Admin adds products");
        
        admin.AddProduct("Mouse", "Accessories", 150, 10);      
        admin.AddProduct("Keyboard", "Accessories", 300, 5);    
        admin.AddProduct("Monitor", "Displays", 2500, 2);       
        admin.AddProduct("Cable", "Accessories", 150, 0);       
        admin.AddProduct("Webcam", "Accessories", -5, 3);       
        admin.DisplayTree();

        System.out.println("");
        System.out.println("Customer browses and searches");
        
        customer.BrowseProducts(true);
        customer.BrowseProducts(false);
        customer.SearchByID(1001);
        customer.SearchByID(1002);
        customer.SearchByPrice(150);
        customer.FilterByPriceRange(100, 400);
        customer.RecommendProducts(400, 2);
        
        System.out.println("");
        System.out.println("Cart and checkout");
        
        customer.AddToCart(1001, 3);
        customer.AddToCart(1001, 2);        
        customer.AddToCart(1003, 5);        
        customer.AddToCart(1002, 1);
        customer.ViewCart();
        
        customer.Checkout();
        
        System.out.println("");
        System.out.println("Admin updates and processes");
        
        admin.UpdatePrice(1002, 500);       
        admin.UpdateStock(1004, 7);
        admin.DisplayTree();
        admin.Dashboard();
        admin.ProcessNextOrder();           
        admin.ProcessNextOrder();           

        System.out.println("");
        System.out.println("Removal and history");
        admin.RemoveProduct(1001);          
        customer.RecentlyViewed();          
        
        
        
        
        
        
        
        
    }
}
        
        
        
        
        
        
        
        
        
        
    

