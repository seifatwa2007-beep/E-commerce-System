/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e.commerce;

import java.util.ArrayList;

/**
 *
 * @author SeifA
 */
public class ECommerceSystem implements AdminActions, ShopActions {

    public static final int FirstOrderID = 5001;

    BinarySearchTree BST = new BinarySearchTree();
    HashTable HT = new HashTable(11);
    LLShopingCart Cart = new LLShopingCart(HT);
    CircularQueue<Order> PendingOrders = new CircularQueue<>(5);
    RecentlyViewedStack Recent = new RecentlyViewedStack();

    private int nextOrderId = FirstOrderID;

    
    
    
    
    
    
    private boolean inPendingOrder(int productId) {
        
        for (int i = 0; i < PendingOrders.size(); i++) {
            if (PendingOrders.get(i).containsProduct(productId)) {
                return true;
            }
        }
        return false;
    }

    
    
    
    
    
    
    private void printProducts(ArrayList<Product> products, String emptyMessage) {
        
        if (products.isEmpty()) {
            System.out.println("  " + emptyMessage);
            return;
        }
        for (Product p : products) {
            System.out.println("  " + p);
        }
    }

    
    
    
  
    // Store employee (admin) commands
    
    @Override
    public void AddProduct(String name, String category, int price, int stock) {
        
        if (name == null || name.isEmpty() || category == null || category.isEmpty()) {
            System.out.println("Name and category cannot be empty.");
            return;
        }
        if (price <= 0) {
            System.out.println("Price must be a positive whole number.");
            return;
        }
        if (stock < 0) {
            System.out.println("Stock cannot be negative.");
            return;
        }

        
        Product product = new Product(name, category, price, stock);
        BST.insert(product);
        HT.insert(product.getID(), product);
        System.out.println("Added: " + product);
     
    }

    
    
    @Override
    public void RemoveProduct(int productId) {
        
        Product product = HT.search(productId);
        
        if (product == null) {
            System.out.println("Product " + productId + " not found.");
            return;
        }
        if (Cart.contains(productId)) {
            System.out.println("Cannot remove product " + productId + ": it is in the cart.");
            return;
        }
        if (inPendingOrder(productId)) {
            System.out.println("Cannot remove product " + productId + ": it is in a pending order.");
            return;
        }

        HT.delete(productId);
        BST.delete(product);        
        System.out.println("Removed: " + product.getName());
    }

    
    
    
    
    
    
    @Override
    public void UpdatePrice(int productId, int newPrice) {
        
        Product product = HT.search(productId);
        
        if (product == null) {
            System.out.println("Product " + productId + " not found.");
            return;
        }
        if (newPrice <= 0) {                       
            System.out.println("Price must be a positive whole number.");
            return;
        }
        if (newPrice == product.getPrice()) {
            System.out.println("Price is already " + newPrice + ".");
            return;
        }

        BST.delete(product);            
        product.setPrice(newPrice);     
        BST.insert(product);            
        System.out.println("Updated: " + product);
    }

    
    
    
    
    
    
    
    
    
    @Override
    public void UpdateStock(int productId, int newStock) {
        
        Product product = HT.search(productId);
        
        if (product == null) {
            System.out.println("Product " + productId + " not found.");
            return;
        }
        if (newStock < 0) {
            System.out.println("Stock cannot be negative.");
            return;
        }
        product.setStock(newStock);     
        System.out.println("Updated: " + product);
    }

    
    
    
    
    
    
    
    
    
    
    
    @Override
    public void DisplayTree() {
        
        if (BST.size() == 0) {
            System.out.println("The catalog is empty.");
            return;
        }
        
        System.out.println();
        BST.display();
        System.out.println();
        
        System.out.println("Size: " + BST.size());
        System.out.println("Height (levels): " + BST.height());
        System.out.println("Leaves: " + BST.countLeaves());
        System.out.println("Cheapest: " + BST.findMin());
        System.out.println("Most expensive: " + BST.findMax());
        System.out.print("Inorder:   ");
        BST.inorder();
        System.out.print("Preorder:  ");
        BST.preorder();
        System.out.print("Postorder: ");
        BST.postorder();
    }

    
    
    
    
    
    
    
    
    @Override
    public void ProcessNextOrder() {
        
        Order order = PendingOrders.Dequeue();   
        
        if (order == null) {
            System.out.println("No pending orders.");
            return;
        }
        order.printReceipt();                       
    }

    
    
    
    
    
    
    
    @Override
    public void Dashboard() {
        
        ArrayList<Product> all = BST.topKCheapest(BST.size());
        int outOfStock = 0;
        
        for (Product p : all) {
            if (p.getStock() == 0) {
                outOfStock++;
            }
        }
        
        System.out.println("=== Dashboard ===");
        System.out.println("Products in catalog : " + BST.size() + " (" + outOfStock + " out of stock)");
        System.out.println("Cart items          : " + Cart.size());
        System.out.println("Pending orders      : " + PendingOrders.size() + " / " + PendingOrders.capacity());
        System.out.println("Recently viewed     : " + Recent.size() + " / " + RecentlyViewedStack.CAPACITY);
        System.out.println("Next order ID       : " + nextOrderId);
        System.out.println("Pending order list:");
        PendingOrders.display();
    }

    
    
    
    
    
    
    
    
    
    // Customer commands
    
    @Override
    public void BrowseProducts(boolean ascending) {
        
        ArrayList<Product> products = ascending
                // ternary operator
                ? BST.topKCheapest(BST.size())
                : BST.topKExpensive(BST.size());
        System.out.println(ascending ? "--- Products, cheapest first ---" : "--- Products, most expensive first ---");
        printProducts(products, "The catalog is empty.");
    }

    
    
    
    
    
    
    
    @Override
    public void SearchByID(int productId) {
        
        Product product = HT.search(productId);
        
        if (product == null) {
            System.out.println("Product " + productId + " not found.");
            return;
        }
        Recent.push(productId);
        System.out.println(product);
    }

    
    
    
    
    @Override
    public void SearchByPrice(int price) {
        
        System.out.println("--- Products priced exactly " + price + " ---");
        printProducts(BST.searchPrice(price), "No product at this price.");
    }
    
    
    
    
    

    @Override
    public void FilterByPriceRange(int min, int max) {
        if (min > max) {
            System.out.println("The minimum cannot be bigger than the maximum.");
            return;
        }
        System.out.println("--- Products between " + min + " and " + max + " ---");
        printProducts(BST.searchRange(min, max), "No product in this range.");
    }

    
    
    
    
    
    @Override
    public void RecommendProducts(int budget, int k) {
        
        if (budget <= 0 || k <= 0) {
            System.out.println("Budget and K must be positive whole numbers.");
            return;
        }
        
        Product closest = BST.findClosest(budget);
        if (closest == null) {
            System.out.println("The catalog is empty.");
            return;
        }
        System.out.println("Closest to your budget of " + budget + ":");
        System.out.println("  " + closest);
        System.out.println(k + " cheapest:");
        printProducts(BST.topKCheapest(k), "none");
        System.out.println(k + " most expensive:");
        printProducts(BST.topKExpensive(k), "none");
    }

    
    
    
    
    
    
    
    @Override
    public void AddToCart(int productId, int quantity) {
        
        if (quantity <= 0) {
            System.out.println("Quantity must be a positive whole number.");
            return;
        }
        Product product = HT.search(productId);
        if (product == null) {
            System.out.println("Product " + productId + " not found.");
            return;
        }
        int wanted = Cart.getQuantity(productId) + quantity;
        
        if (wanted > product.getStock()) {
            System.out.println("Not enough stock for " + product.getName() + " (available: " + product.getStock() + ", already in cart: " + Cart.getQuantity(productId) + ").");
            return;
        }
        Cart.add(productId, quantity);
        System.out.println("Added " + quantity + " x " + product.getName() + " to the cart.");
    }

    
    
    
    
    
    @Override
    public void RemoveFromCart(int productId) {
        if (Cart.remove(productId)) {
            System.out.println("Removed product " + productId + " from the cart.");
        } else {
            System.out.println("Product " + productId + " is not in the cart.");
        }
    }

    
    
    @Override
    public void ViewCart() {
        Cart.display();
    }

    
    
    
    
    
    @Override
    public void Checkout() {
        // break cases
        if (Cart.isEmpty()) {
            System.out.println("The cart is empty.");
            return;
        }
        if (PendingOrders.isFull()) {
            System.out.println("Checkout failed: the pending orders queue is full.");
            return;
        }

        for (CartItem item = Cart.getHead(); item != null; item = item.next) {
            Product product = HT.search(item.productId);
            if (product == null) {
                System.out.println("Checkout failed: product " + item.productId + " no longer exists.");
                return;
            }
            if (item.quantity > product.getStock()) {
                System.out.println("Checkout failed: not enough stock for " + product.getName() + " (available: " + product.getStock() + ", in cart: " + item.quantity + ").");
                return;
            }
        }

        // working checkout
        int n = Cart.size();
        int[] ids = new int[n];
        String[] names = new String[n];
        int[] quantities = new int[n];
        int[] prices = new int[n];

        int i = 0;
        for (CartItem item = Cart.getHead(); item != null; item = item.next) {
            Product product = HT.search(item.productId);
            ids[i] = product.getID();
            names[i] = product.getName();
            quantities[i] = item.quantity;
            prices[i] = product.getPrice();                          
            product.setStock(product.getStock() - item.quantity);   
            i++;
        }

        Order order = new Order(nextOrderId++, ids, names, quantities, prices);
        PendingOrders.Enqueue(order);
        Cart.clear();
        System.out.println("Order #" + order.getOrderId() + " placed. Total: " + order.getTotal());
    }

    
    
    
    
    
    
    @Override
    public void RecentlyViewed() {
        Recent.display(HT);     
    }
    
    
    
    
    
    
    
    
}