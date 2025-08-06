
# 📝 Java LinkedList

## Implementasi Linked List dalam Java
Proyek Java yang menunjukkan implementasi struktur data linked list dengan operasi dasar seperti penambahan, penghapusan, dan pencarian.

## 📖 Deskripsi Proyek
Proyek pembelajaran Java yang mengimplementasikan struktur data linked list menggunakan kelas `ListNode` dan `LinkedList`. Proyek ini mencakup:

- 📊 **LinkedList.java**: Kelas yang mengelola operasi pada linked list, termasuk `addFirst`, `addLast`, `removeFirst`, `removeLast`, `search`, dan `toString` untuk menampilkan elemen.
- 🔍 **ListNode.java**: Kelas yang mendefinisikan node dengan atribut `elemen`, `next`, dan `prev` untuk mendukung struktur linked list.
- 🛠️ **MainLinkedList.java**: Kelas utama yang menguji fungsionalitas linked list dengan menambahkan elemen (8, 15, 26, 14), menghapus elemen, dan mencari elemen tertentu.

## 🧠 Teknologi
- Java

## 📂 Struktur File
```
Java_DoublyLinkedList/
├── LinkedList.java           # 📊 Implementasi kelas linked list
├── ListNode.java             # 🔍 Definisi node untuk linked list
├── MainLinkedList.java       # 🛠️ Skrip utama untuk pengujian
```

## 🟢 Catatan:
- Pastikan Anda memiliki Java Development Kit (JDK) yang terinstal.
- Linked list ini menggunakan pendekatan dengan pointer `prev` dan `next`.
- Pengecualian akan dilempar jika mencoba menghapus dari linked list kosong.

## 📈 Contoh Output

```
Setelah menambahkan 8 di awal: 8
Setelah menambahkan 15 di awal: 15 8
Setelah menambahkan 26 di akhir: 15 8 26
Setelah menambahkan 14 di akhir: 15 8 26 14
Data 14 ditemukan
Setelah menghapus data di posisi akhir: 15 8 26
Exception: Tidak dapat menghapus dari daftar kosong
```

## 👨‍💻 Pengembang
**MBAHSINGO22**  
🔗 [GitHub](https://github.com/MBAHSINGO22)
