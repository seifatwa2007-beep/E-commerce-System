/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e.commerce;

/**
 *
 * @author SeifA
 */
public class Product {

    private String name;
    private String category;
    private int ID;
    private int price;      // positive whole number
    private int stock;      // zero or more, never negative
    private static int count = 1000;   // first product gets ID 1001, IDs are never reused

    public Product(String name, String category, int price, int stock) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        count++;
        this.ID = count;
    }

    //////////////////////////////////////////////////
    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    //////////////////////////////////////////////////
    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getID() {
        return ID;
    }

    public int getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    @Override
    public String toString() {
        
        String text = "ID " + ID + " | " + name + " | " + category + " | Price: " + price + " | Stock: " + stock;
        
        if (stock == 0) {
            text += " [OUT OF STOCK]";
        }
        return text;
    }
}

