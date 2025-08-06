package PERTEMUAN10;

public class ListNode {
    // Atribut integer untuk menyimpan nilai elemen dari node
    int elemen; 
    // Atribut untuk menyimpan referensi ke node berikutnya dalam linked list
    ListNode next; 
    // Atribut untuk menyimpan referensi ke node sebelumnya dalam doubly linked list
    ListNode prev; 

    // Konstruktor tanpa parameter
    public ListNode() {
        this.elemen = 0;  // Inisialisasi elemen dengan nilai 0
        this.next = null; // Inisialisasi next dengan null, menandakan tidak ada node berikutnya
        this.prev = null; // Inisialisasi prev dengan null, menandakan tidak ada node sebelumnya
    }

    // Konstruktor dengan parameter elemen 
    public ListNode(int elemen) {
        this.elemen = elemen; // Inisialisasi elemen dengan nilai yang diberikan
        this.next = null;     // Inisialisasi next dengan null, menandakan tidak ada node berikutnya
        this.prev = null;     // Inisialisasi prev dengan null, menandakan tidak ada node sebelumnya
    }

    // Konstruktor dengan parameter elemen, next, dan prev
    public ListNode(int elemen, ListNode next, ListNode prev) {
        this.elemen = elemen; // Inisialisasi elemen dengan nilai yang diberikan
        this.next = next;     // Inisialisasi next dengan referensi node berikutnya yang diberikan
        this.prev = prev;     // Inisialisasi prev dengan referensi node sebelumnya yang diberikan
    }
}
