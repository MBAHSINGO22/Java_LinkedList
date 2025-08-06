package PERTEMUAN10;

public class MainLinkedList {
    public static void main(String[] args) {
        // Membuat objek LinkedList baru
        LinkedList list = new LinkedList();

        try {
            // Menambahkan elemen 8 di awal linked list
            list.addFirst(8);
            System.out.println("Setelah menambahkan 8 di awal: " + list); // Menampilkan linked list

            // Menambahkan elemen 15 di awal linked list
            list.addFirst(15);
            System.out.println("Setelah menambahkan 15 di awal: " + list); // Menampilkan linked list

            // Menambahkan elemen 26 di akhir linked list
            list.addLast(26);
            System.out.println("Setelah menambahkan 26 di akhir: " + list); // Menampilkan linked list

            // Menambahkan elemen 14 di akhir linked list
            list.addLast(14);
            System.out.println("Setelah menambahkan 14 di akhir: " + list); // Menampilkan linked list

            // Mencari elemen 14 dalam linked list
            ListNode foundNode = list.search(14);
            // Menampilkan hasil pencarian
            System.out.println(foundNode != null ? "Data 14 ditemukan" : "Data 14 tidak ditemukan");

            // Menghapus elemen di posisi akhir linked list
            list.removeLast();
            System.out.println("Setelah menghapus data di posisi akhir: " + list); // Menampilkan linked list

            // Menghapus elemen di posisi akhir linked list
            list.removeLast();
            System.out.println("Setelah menghapus data di posisi akhir: " + list); // Menampilkan linked list

            // Menghapus elemen di posisi awal linked list
            list.removeFirst();
            System.out.println("Setelah menghapus data di posisi awal: " + list); // Menampilkan linked list

            // Menghapus elemen di posisi awal linked list
            list.removeFirst();
            System.out.println("Setelah menghapus data di posisi awal: " + list); // Menampilkan linked list

            // Mencoba menghapus elemen di posisi awal linked list yang kosong
            list.removeFirst();
        } catch (Exception e) {
            // Menangkap dan menampilkan pesan pengecualian jika terjadi kesalahan
            System.out.println("Exception: " + e.getMessage());
        }
    }
}

