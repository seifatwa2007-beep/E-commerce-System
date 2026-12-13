/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package e.commerce;

import java.util.ArrayList;

 class Node {

    Product data;
    Node left;
    Node right;

    public Node(Product data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class BinarySearchTree {

    Node root = null;

    //To Compare between products
    private int compareProducts(Product p1, Product p2) {

        if (p1.getPrice() < p2.getPrice()) {
            return -1;
        } else if (p1.getPrice() > p2.getPrice()) {
            return 1;
        } else {
            if (p1.getID() < p2.getID()) {
                return -1;
            } else if (p1.getID() > p2.getID()) {
                return 1;
            } else {
                return 0;
            }
        }
    }

    //To Insert Product
    public void insert(Product product) {
        root = insert(root, product);
    }

    private Node insert(Node current, Product product) {
        if (current == null) {
            Node newNode = new Node(product);

            return newNode;
        }

        int result = compareProducts(product, current.data);

        if (result < 0) {
            current.left = insert(current.left, product);
        } else if (result > 0) {
            current.right = insert(current.right, product);
        }

        return current;
    }

// To search Product by price
    public ArrayList<Product> searchPrice(double price) {

        ArrayList<Product> result = new ArrayList<>();

        searchPrice(root, price, result);

        return result;
    }

    private void searchPrice(Node current, double price, ArrayList<Product> result) {

        if (current == null) {
            return;
        }

        if (price < current.data.getPrice()) {

            searchPrice(current.left, price, result);
        } else if (price > current.data.getPrice()) {

            searchPrice(current.right, price, result);
        } else {
            result.add(current.data);

            searchPrice(current.left, price, result);

            searchPrice(current.right, price, result);
        }
    }

    public void delete(Product product) {
        root = deleteNode(root, product);
    }

    private Node deleteNode(Node current, Product product) {

        // General case
        if (current == null) {
            return null;
        }

        int result = compareProducts(product, current.data);

        if (result < 0) {
            current.left = deleteNode(current.left, product);
        } else if (result > 0) {
            current.right = deleteNode(current.right, product);
        } else {

            // Case1: without any child
            if (current.left == null && current.right == null) {
                return null;
            }

            // Case2: with one child
            if (current.left == null) {
                return current.right;
            }

            if (current.right == null) {
                return current.left;
            }

            // Case3: with two children
            Node temp = findMinNode(current.right);

            current.data = temp.data;

            current.right = deleteNode(current.right, temp.data);
        }
        return current;

    }
//Helper Method 

    private Node findMinNode(Node minNode) {
        while (minNode.left != null) {
            minNode = minNode.left;
        }
        return minNode;
    }

// Traversing Using DFT (inorder,preorder,postorder)
// inorder (left,root,right)
    public void inorder() {
        inorder(root);
        System.out.println();
    }

    private void inorder(Node current) {
        if (current != null) {
            inorder(current.left);
            System.out.print(current.data.getName() + " ");
            inorder(current.right);
        }
    }
// preorder (root,left,right)

    public void preorder() {
        preorder(root);
        System.out.println();
    }

    private void preorder(Node current) {
        if (current != null) {
            System.out.print(current.data.getName() + " ");
            preorder(current.left);
            preorder(current.right);
        }
    }
// postorder (left,right,root)

    public void postorder() {
        postorder(root);
        System.out.println();
    }

    private void postorder(Node current) {
        if (current != null) {
            postorder(current.left);
            postorder(current.right);
            System.out.print(current.data.getName() + "  ");
        }
    }
// to display the Height of tree

    public int height() {
        return height(root);
    }

    private int height(Node current) {
        if (current == null) {
            return 0;
        }

        int leftHeight = height(current.left);
        int rightHeight = height(current.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }
// to display the size of tree

    public int size() {
        return size(root);
    }

    private int size(Node current) {
        if (current == null) {
            return 0;
        }

        return 1 + size(current.left) + size(current.right);
    }
// to display number of leaves of tree

    public int countLeaves() {
        return countLeaves(root);
    }

    private int countLeaves(Node current) {
        if (current == null) {
            return 0;
        }
        if (current.left == null && current.right == null) {
            return 1;
        }

        return countLeaves(current.left) + countLeaves(current.right);
    }
// to find minimun Product

    public Product findMin() {
        if (root == null) {
            return null;
        }
        Node current = root;

        while (current.left != null) {
            current = current.left;

        }
        return current.data;
    }
// find maximum Product

    public Product findMax() {
        if (root == null) {
            return null;
        }
        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }
//to display the tree 

    public void display() {
        if (root == null) {
            System.out.println("Tree is Empty");
            return;
        }
        display(root, 0);
    }

    private void display(Node current, int level) {
        if (current == null) {
            return;
        }

        display(current.right, level + 1);

        for (int i = 0; i < level; i++) {

            System.out.print("       ");
        }
        System.out.println("|--" + current.data.getName() + " - " + current.data.getPrice());

        display(current.left, level + 1);
    }

// to search the product by their Range of Price (Min, Max)
    public ArrayList<Product> searchRange(double min, double max) {
        ArrayList<Product> result = new ArrayList<>();

        searchRange(root, min, max, result);

        return result;
    }

    private void searchRange(Node current, double min, double max, ArrayList<Product> result) {

        if (current == null) {
            return;
        }

        if (current.data.getPrice() >= min && current.data.getPrice() <= max) {
            result.add(current.data);
        }
        searchRange(current.left, min, max, result);
        searchRange(current.right, min, max, result);
    }

// to find a products that close to a specific closes price 
    public Product findClosest(double budget) {

        Product closest = null;

        if (root == null) {
            return null;
        }

        closest = root.data;
        closest = findClosest(root, budget, closest);

        return closest;
    }

    private Product findClosest(Node current, double budget, Product closest) {

        if (current == null) {
            return closest;
        }

        double currentDiff = Math.abs(current.data.getPrice() - budget);

        double closestDiff = Math.abs(closest.getPrice() - budget);

        if (currentDiff < closestDiff) {
            closest = current.data;
        }
        closest = findClosest(current.left, budget, closest);
        closest = findClosest(current.right, budget, closest);

        return closest;
    }
//Find the Top Cheapest Products

    public ArrayList<Product> topKCheapest(int k) {

        ArrayList<Product> result = new ArrayList<>();

        if (root == null || k <= 0) {
            return result;
        }

        topKCheapest(root, k, result);
        return result;
    }

    private void topKCheapest(Node current, int k, ArrayList<Product> result) {

        if (current == null || result.size() >= k) {
            return;
        }

        topKCheapest(current.left, k, result);

        if (result.size() < k) {
            result.add(current.data);
        }

        topKCheapest(current.right, k, result);

    }

//Find the Top Expensive Products
    public ArrayList<Product> topKExpensive(int k) {

        ArrayList<Product> result = new ArrayList<>();

        if (root == null || k <= 0) {
            return result;
        }

        topKExpensive(root, k, result);
        return result;
    }

    private void topKExpensive(Node current, int k, ArrayList<Product> result) {

        if (current == null || result.size() >= k) {
            return;
        }

        topKExpensive(current.right, k, result);

        if (result.size() < k) {
            result.add(current.data);
        }

        topKExpensive(current.left, k, result);

    }
}
