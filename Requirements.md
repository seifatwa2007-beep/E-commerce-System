1. Brief
The Smart E-Commerce System lets the store employee (admin) manage products and process customer orders. Customers can browse products by price, filter products within a budget, find recommendations and place orders. The product catalog is organized as a Binary Search Tree (BST).
You will use these data structures: a BST for the product catalog, a hash table for product ID lookup, a linked list for the shopping cart, a circular queue for pending orders, and a stack for recently viewed products.
2. Objectives and System Requirements
•  Admin: adds, removes and updates products; displays the tree and its statistics; processes pending orders and views the dashboard.
•  Customer: browses and searches products, filters by price, finds budget recommendations, manages the cart, places orders and views recent products.
3. Functionalities
•  Add product: enter name, category, price and stock. Assign an automatic product ID and insert the product into the BST and hash table.
•  Remove product: find by ID and delete from both structures. Reject removal if the product is in the cart or a pending order.
•  Update product: change price or stock. A price change requires deleting and reinserting the BST node using its new key.
•  Browse products: display products in ascending or descending price order using tree traversal.
•  Search and filter: search by ID using the hash table, search by exact price or price range using the BST.
•  Recommend products: find the product closest to a target budget and display the K cheapest or K most expensive products.
•  Cart and orders: add or remove cart items, place an order and process orders in FIFO order.
•  Recently viewed: display products from most recent to oldest using the stack.

 Binary Search Tree requirements
•  Each product contains productId, name, category, price and stock. Each BST node contains a product reference, left and right references.
•  Order nodes by price. If prices are equal, use product ID as the second key (smaller ID goes left). All products must remain searchable even when prices are equal.
•  Implement insert(), searchPrice(), delete(), inorder(), preorder(), postorder(), findMin(),
findMax(), height(), size(), countLeaves() and display(). Height is measured in levels; an empty tree has height 0.
•  Implement searchRange(min, max), findClosest(budget), topKCheapest(k) and
topKExpensive(k). Range limits are inclusive. Use BST ordering to skip unnecessary branches and stop top-K traversal after K results.
•  Deletion must handle a leaf, a node with one child and a node with two children. Price updates must preserve the BST order. Display the tree structure and handle an empty tree safely.
Store rules
•  Start with an empty store. Product IDs start at 1001 and order IDs at 5001. IDs increase by 1 and are never reused. Prices and quantities are positive whole numbers; stock may be zero but never negative.
•  Use one active customer cart. Each item stores the product ID and quantity. Adding the same product increases its quantity. Check available stock when adding to the cart and again when placing an order.
•  Order queue capacity is 5; recent history stack capacity is 10; hash table has 11 buckets with separate chaining. Keep these values as constants.
•  At checkout, validate the entire cart and queue capacity before changing anything. A successful order saves item names, quantities and current prices, reserves stock by reducing it, receives an order ID and clears the cart. Failed checkout changes nothing.
•  Processing the next order removes it from the queue and displays its receipt; do not reduce stock again. Pending orders retain their original prices. Reject stock changes below zero.
•  Exact price searches return all matches. For equally close recommendations choose the lower price, then lower ID. Top-K results include all products up to K, or fewer if the catalog is smaller. Recommendations include out-of-stock products, clearly marked.
•  A successful customer ID lookup pushes the product ID onto the recent history stack. If full, clear the history before pushing. Skip deleted products when displaying history.
