package e.commerce;

class HashNode {
    int key;
    Product value;
    HashNode next;

    HashNode(int key, Product value) {
        this.key = key;
        this.value = value;
        next = null;
    }
}

public class HashTable {
    private HashNode[] table;
    private int capacity;

    HashTable(int capacity) {
        this.capacity = capacity;
        table = new HashNode[capacity];
    }

    private int hash(int key) {
        return Math.floorMod(key, capacity);
    }

    public void insert(int key, Product value) {
        int index = hash(key);
        HashNode current = table[index];

        while (current != null) {
            if (current.key == key) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        HashNode newNode = new HashNode(key, value);
        newNode.next = table[index];
        table[index] = newNode;
    }

    public Product search(int key) {
        HashNode current = table[hash(key)];

        while (current != null) {
            if (current.key == key)
                return current.value;
            current = current.next;
        }
        return null;
    }

    public void delete(int key) {
        int index = hash(key);
        HashNode current = table[index];
        HashNode previous = null;

        while (current != null) {
            if (current.key == key) {
                if (previous == null)
                    table[index] = current.next;
                else
                    previous.next = current.next;

                System.out.println("Key " + key + " deleted.");
                return;
            }
            previous = current;
            current = current.next;
        }
        System.out.println("Key " + key + " not found.");
    }

    public void display() {
        for (int i = 0; i < capacity; i++) {
            System.out.print(i + ": ");
            HashNode current = table[i];

            if (current == null)
                System.out.print("empty");

            while (current != null) {
                System.out.print("(" + current.key + ", "
                                 + current.value + ") -> ");
                current = current.next;
            }
            System.out.println("null");
        }
    }

    private int frequency(Product value) {
        int count = 0;
        for (int i = 0; i < capacity; i++) {
            HashNode current = table[i];
            while (current != null) {
                if (current.value.equals(value))
                    count++;
                current = current.next;
            }
        }
        return count;
    }

    private boolean appearedBefore(int bucket, HashNode target) {
        for (int i = 0; i <= bucket; i++) {
            HashNode current = table[i];
            while (current != null &&
                   !(i == bucket && current == target)) {
                if (current.value.equals(target.value))
                    return true;
                current = current.next;
            }
        }
        return false;
    }

    public void findDuplicates() {
        boolean found = false;

        for (int i = 0; i < capacity; i++) {
            HashNode current = table[i];
            while (current != null) {
                if (!appearedBefore(i, current)) {
                    int count = frequency(current.value);
                    if (count > 1) {
                        System.out.println(current.value + " -> "
                                           + count + " occurrences");
                        found = true;
                    }
                }
                current = current.next;
            }
        }

        if (!found)
            System.out.println("No duplicate values.");
    }

    public void mostFrequent() {
        int max = 0;

        for (int i = 0; i < capacity; i++) {
            HashNode current = table[i];
            while (current != null) {
                max = Math.max(max, frequency(current.value));
                current = current.next;
            }
        }

        if (max == 0) {
            System.out.println("Hash Table is empty.");
            return;
        }

        System.out.println("Most frequent value(s):");
        for (int i = 0; i < capacity; i++) {
            HashNode current = table[i];
            while (current != null) {
                if (!appearedBefore(i, current) &&
                    frequency(current.value) == max) {
                    System.out.println(current.value + " -> "
                                       + max + " occurrences");
                }
                current = current.next;
            }
        }
    }

    public static void main(String[] args) {
        HashTable ht = new HashTable(7);

        /*ht.insert(10, "Apple");
        ht.insert(17, "Orange");
        ht.insert(24, "Apple");
        ht.insert(5, "Banana");
        ht.insert(12, "Orange");
        ht.insert(19, "Apple");

        System.out.println("Search 17: " + ht.search(17));
        System.out.println("Search 99: " + ht.search(99));

        System.out.println("\nHash Table:");
        ht.display();

        System.out.println("\nDuplicates:");
        ht.findDuplicates();

        System.out.println("\nMost frequent:");
        ht.mostFrequent();

        ht.delete(24);
        System.out.println("\nAfter deletion:");
        ht.display();
*/
    }
}
