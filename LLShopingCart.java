/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e.commerce;

/** One node of the cart's linked list: product ID and quantity. */
 class CartItem {

    final int productId;
    int quantity;
    CartItem next;

    CartItem(int productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }
}


public class LLShopingCart {
    
    private final HashTable catalog;   // used by display() for names and prices
    private CartItem head;
    private int count;                        // number of different products

    public LLShopingCart(HashTable catalog) {
        this.catalog = catalog;
    }

    private CartItem find(int productId) {
        for (CartItem item = head; item != null; item = item.next) {
            if (item.productId == productId) {
                return item;
            }
        }
        return null;
    }

    /**
     * A product already in the cart gets a bigger quantity; a new one goes at
     * the end.
     */
    public void add(int productId, int quantity) {
        CartItem existing = find(productId);
        if (existing != null) {
            existing.quantity += quantity;
            return;
        }
        CartItem item = new CartItem(productId, quantity);
        if (head == null) {
            head = item;
        } else {
            CartItem last = head;
            while (last.next != null) {
                last = last.next;
            }
            last.next = item;
        }
        count++;
    }

    public boolean remove(int productId) {
        CartItem previous = null;
        for (CartItem item = head; item != null; item = item.next) {
            if (item.productId == productId) {
                if (previous == null) {
                    head = item.next;
                } else {
                    previous.next = item.next;
                }
                count--;
                return true;
            }
            previous = item;
        }
        return false;
    }

    public boolean contains(int productId) {
        return find(productId) != null;
    }

    public int getQuantity(int productId) {
        CartItem item = find(productId);
        if (item == null) {
            return 0;
        } else {
            return item.quantity;
        }
    }

    CartItem getHead() {
        return head;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        return count;
    }

    public void clear() {
        head = null;
        count = 0;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("The cart is empty.");
            return;
        }
        long total = 0;
        for (CartItem item = head; item != null; item = item.next) {
            Product product = catalog.search(item.productId);
            long lineTotal = (long) product.getPrice() * item.quantity;
            total += lineTotal;
            System.out.println("ID " + item.productId + " | " + product.getName() + " | "
                    + item.quantity + " x " + product.getPrice() + " = " + lineTotal);
        }
        System.out.println("Cart total at current prices: " + total);
    }
}
