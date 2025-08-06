package PERTEMUAN10;

public class LinkedList {
    // Atribut untuk menyimpan referensi ke head node dari linked list
    private ListNode head;
    // Atribut untuk menyimpan ukuran linked list
    private int size;

    // Konstruktor default, menginisialisasi head dengan null dan size dengan 0
    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    // Metode private untuk menambahkan elemen sebelum node yang diberikan
    private void addBefore(int elemen, ListNode node) {
        ListNode newNode = new ListNode(elemen); // Membuat node baru dengan elemen yang diberikan
        if (node == null) {
            this.head = newNode; // Jika node yang diberikan null, head diatur ke newNode
        } else {
            newNode.next = node; // Mengatur next dari newNode ke node yang diberikan
            if (node.prev != null) {
                newNode.prev = node.prev; // Mengatur prev dari newNode ke prev dari node yang diberikan
                node.prev.next = newNode; // Menghubungkan prev node ke newNode
            }
            node.prev = newNode; // Mengatur prev dari node yang diberikan ke newNode
        }
        this.size++; // Meningkatkan ukuran linked list
    }

    // Metode untuk menambahkan elemen di awal linked list
    public void addFirst(int elemen) {
        addBefore(elemen, this.head); // Memanggil addBefore dengan elemen dan head sebagai node yang diberikan
    }

    // Metode untuk menambahkan elemen di akhir linked list
    public void addLast(int elemen) {
        if (this.head == null) {
            addBefore(elemen, null); // Jika head null, tambahkan di awal linked list
        } else {
            ListNode temp = this.head;
            while (temp.next != null) {
                temp = temp.next; // Menelusuri hingga node terakhir
            }
            addBefore(elemen, temp.next); // Menambahkan elemen setelah node terakhir
        }
    }

    // Metode private untuk menghapus node yang diberikan dan mengembalikan elemen yang dihapus
    private int remove(ListNode node) {
        if (node == null) {
            throw new IllegalArgumentException("Node yang akan dihapus tidak boleh null"); 
        }
        if (node.prev != null) {
            node.prev.next = node.next; // Menghubungkan next dari prev node ke next node
        } else {
            this.head = node.next; // Jika prev node null, atur head ke next node
        }
        if (node.next != null) {
            node.next.prev = node.prev; // Menghubungkan prev dari next node ke prev node
        }
        int elemen = node.elemen; // Menyimpan elemen dari node yang akan dihapus
        node = null; // Menghapus referensi node
        this.size--; // Mengurangi ukuran linked list
        return elemen; // Mengembalikan elemen yang dihapus
    }

    // Metode untuk menghapus node pertama dan mengembalikan elemen yang dihapus
    public int removeFirst() {
        if (this.head == null) {
            throw new IllegalStateException("Tidak dapat menghapus dari daftar kosong"); 
        }
        return remove(this.head); // Menghapus node pertama
    }

    // Metode untuk menghapus node terakhir dan mengembalikan elemen yang dihapus
    public int removeLast() {
        if (this.head == null) {
            throw new IllegalStateException("Tidak dapat menghapus dari daftar kosong"); 
        }
        ListNode temp = this.head;
        while (temp.next != null) {
            temp = temp.next; // Menelusuri hingga node terakhir
        }
        return remove(temp); // Menghapus node terakhir
    }

    // Metode untuk mencari node dengan elemen yang diberikan
    public ListNode search(int elemen) {
        ListNode temp = this.head;
        while (temp != null) {
            if (temp.elemen == elemen) {
                return temp; // Jika ditemukan node dengan elemen yang sesuai, kembalikan node tersebut
            }
            temp = temp.next; // Lanjutkan ke node berikutnya
        }
        return null; // Jika tidak ditemukan, kembalikan null
    }

    // Metode untuk mendapatkan ukuran linked list
    public int size() {
        return this.size;
    }

    // Metode untuk mengecek apakah linked list kosong
    public boolean isEmpty() {
        return this.size == 0;
    }

    // Metode untuk mengembalikan representasi string dari linked list
    public String toString() {
        StringBuilder sb = new StringBuilder();
        ListNode temp = this.head;
        while (temp != null) {
            sb.append(temp.elemen).append(" "); // Menambahkan elemen dari setiap node ke StringBuilder
            temp = temp.next; // Lanjutkan ke node berikutnya
        }
        return sb.toString().trim(); // Mengembalikan string yang terbentuk
    }
}


