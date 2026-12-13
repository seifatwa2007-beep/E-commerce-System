/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package e.commerce;

/**
 *
 * @author SeifA
 */

public interface AdminActions {

    public void AddProduct(String name, String category, int price, int stock);

    public void RemoveProduct(int productId);

    public void UpdatePrice(int productId, int newPrice);

    public void UpdateStock(int productId, int newStock);

    public void DisplayTree();

    public void ProcessNextOrder();

    public void Dashboard();

}
