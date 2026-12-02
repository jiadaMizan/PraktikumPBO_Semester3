# Kreanova Desktop (Swing)

Versi desktop dari layar pre-order **Fastender / Kreanova** (proyek web kelompok 6),
dibuat untuk memenuhi bagian *proyek studi kasus sendiri* pada Jobsheet 13
(GUI dengan NetBeans Matisse - Bagian 1).

## Layar

1. `KreanovaOrdersFrame` - daftar pesanan pre-order (JTable 4 kolom, tombol
   **Muat Ulang** dan **Buat Pesanan**). Tombol Muat Ulang memperbarui tabel dan
   `statusLabel`; Alt+M adalah mnemoniknya.
2. `KreanovaOrderForm` - formulir pemesanan (3 JTextField, 1 JTextArea,
   1 JPasswordField, tombol **Simpan Pesanan**, dan `resultLabel`). Isian wajib:
   nama pemilik, nomor HP, produk, dan kode verifikasi minimal 4 digit.

## Struktur

```
src/main/java/id/ac/polinema/
  Main.java
  model/        Customer, Order, OrderStatus
  repository/   OrderRepository (interface), InMemoryOrderRepository
  service/      OrderService
  ui/           KreanovaOrdersFrame (+ .form), KreanovaOrderForm (+ .form)
```

Tampilan hanya bergantung pada `OrderService`; `OrderService` hanya mengenal
interface `OrderRepository`, sehingga penyimpanan in-memory bisa diganti
(database/API) tanpa mengubah kelas layar.

## Menjalankan

- NetBeans: **File > Open Project** lalu pilih folder `kreanova` (Maven),
  kemudian **Run Project (F6)**.
- Baris perintah: `mvn -q compile exec:java`.

Proyek memakai JDK 21 (`maven.compiler.release`) dan tidak memiliki dependensi
eksternal.

## Screenshot

Hasil tangkapan layar ada di folder `../screenshots` dan sudah disisipkan ke
laporan `11_Jiada Mizan Firdaus_J13.docx`.