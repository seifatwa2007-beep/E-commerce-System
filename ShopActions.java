/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package e.commerce;

/**
 *
 * @author SeifA
 */
public interface ShopActions {

    public void BrowseProducts(boolean ascending);

    public void SearchByID(int productId);

    public void SearchByPrice(int price);

    public void FilterByPriceRange(int min, int max);

    public void RecommendProducts(int budget, int k);

    public void AddToCart(int productId, int quantity);

    public void RemoveFromCart(int productId);

    public void ViewCart();

    public void Checkout();

    public void RecentlyViewed();

}