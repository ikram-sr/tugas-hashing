class Node {
    int key;
    String value;
    Node next;

    Node(int key, String value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

class HashTable {
    private static final int INITIAL_CAPACITY = 10;
    private final Node[] table;

    HashTable() {
        table = new Node[INITIAL_CAPACITY];
    }

    private int hash(int key) {
        return Math.floorMod(key, table.length);
    }

    public void insert(int key, String value) {
        int index = hash(key);
        Node current = table[index];

        // Jika key sudah ada, perbarui value agar key tetap unik.
        while (current != null) {
            if (current.key == key) {
                current.value = value;
                return;
            }
            current = current.next;
        }

        Node newNode = new Node(key, value);
        if (table[index] == null) {
            table[index] = newNode;
            return;
        }

        // Separate chaining: tambahkan node baru di akhir linked list.
        current = table[index];
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public String search(int key) {
        int index = hash(key);
        Node current = table[index];

        while (current != null) {
            if (current.key == key) {
                return current.value;
            }
            current = current.next;
        }
        return "Tidak ditemukan";
    }

    public boolean remove(int key) {
        int index = hash(key);
        Node current = table[index];
        Node previous = null;

        while (current != null) {
            if (current.key == key) {
                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public void display() {
        for (int i = 0; i < table.length; i++) {
            System.out.print("[" + i + "] ");
            Node current = table[i];

            if (current == null) {
                System.out.println("kosong");
                continue;
            }

            while (current != null) {
                System.out.print("(" + current.key + ", " + current.value + ")");
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }
            System.out.println();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        HashTable hashTable = new HashTable();

        // Test case 1: insertion, termasuk collision pada indeks 2.
        hashTable.insert(12, "Andi");
        hashTable.insert(22, "Budi");
        hashTable.insert(32, "Citra");
        hashTable.insert(7, "Dewi");
        hashTable.insert(17, "Eko");

        System.out.println("=== Kondisi Hash Table setelah insert ===");
        hashTable.display();

        // Test case 2: search key yang ada dan tidak ada.
        System.out.println("\n=== Pengujian search ===");
        System.out.println("search(22) = " + hashTable.search(22));
        System.out.println("search(99) = " + hashTable.search(99));

        // Test case 3: remove key yang ada dan tidak ada.
        System.out.println("\n=== Pengujian remove ===");
        System.out.println("remove(22) = " +
                (hashTable.remove(22) ? "Berhasil dihapus" : "Tidak ditemukan"));
        System.out.println("remove(99) = " +
                (hashTable.remove(99) ? "Berhasil dihapus" : "Tidak ditemukan"));

        System.out.println("\n=== Kondisi Hash Table setelah remove(22) ===");
        hashTable.display();
    }
}
