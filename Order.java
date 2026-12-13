/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e.commerce;

/**
 *
 * @author SeifA
 */
public class Order {
    
    private final int orderId;
    private final int[] productIds;
    private final String[] names;
    private final int[] quantities;
    private final int[] prices;     

    public Order(int orderId, int[] productIds, String[] names, int[] quantities, int[] prices) {
        this.orderId = orderId;
        this.productIds = productIds;
        this.names = names;
        this.quantities = quantities;
        this.prices = prices;
    }

    public int getOrderId() {
        return orderId;
    }

    public boolean containsProduct(int productId) {
        for (int i = 0; i < productIds.length; i++) {
            if (productIds[i] == productId) {
                return true;
            }
        }
        return false;
    }

    public long getTotal() {
        long total = 0;
        for (int i = 0; i < productIds.length; i++) {
            total += (long) quantities[i] * prices[i];
        }
        return total;
    }

    public void printReceipt() {
        
        System.out.println("=== Receipt: Order #" + orderId + " ===");
        
        for (int i = 0; i < productIds.length; i++) {
            long line = (long) quantities[i] * prices[i];
            System.out.println("  ID " + productIds[i] + " | " + names[i] + " | " + quantities[i] + " x " + prices[i] + " = " + line);
        }
        
        System.out.println("  Total: " + getTotal());
    }

    
    
    
    @Override
    public String toString() {
        return "Order #" + orderId + " | " + productIds.length + " product(s) | total " + getTotal();
    }
}
