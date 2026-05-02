# LEC Group 3 – Team Assignment 3

**Mata Kuliah:** COSC6025 – Data Structures and Algorithm Analysis  
**BINUS University Online – Week 8**

## Anggota Kelompok

| Nama | NIM |
|------|-----|
| Muhammad Dhiyaul Haq | 2902736934 |
| Willy Zaki | 2902744450 |
| Irwan Syah | 2902704195 |
| Mochammad Chafiedz Afrilian | 2902731800 |
| Mochammad Irfansyah | 2902715596 |

## Deskripsi Program

Program manajemen playlist musik berbasis Java yang mengimplementasikan **fungsi rekursif** untuk analisis data playlist. Program terdiri dari dua bagian utama:

1. **PlaylistRekursif.java** – File utama Tugas ke-3. Mendemonstrasikan tiga fungsi rekursif:
   - `totalDurasi()` – menghitung total durasi seluruh lagu (O(n))
   - `tampilkanMundur()` – menampilkan playlist dari lagu terakhir ke pertama (O(n))
   - `cariDurasiTerpanjang()` – mencari lagu dengan durasi terpanjang (O(n))
   - Dilengkapi pengukuran waktu eksekusi menggunakan `System.nanoTime()`

2. **PlaylistOOP.java** – Sistem menu interaktif (Admin & Member) dari tugas sebelumnya.

## Struktur Proyek

```
src/
├── PlaylistRekursif.java       # Main – Tugas ke-3
├── PlaylistOOP.java            # Main – Sistem menu interaktif
├── entity/
│   ├── lagu/Lagu.java          # Entity class lagu
│   └── user/ (User, Admin, Member)
└── usecase/PlaylistModule.java # Business logic playlist
```

## Cara Menjalankan

```bash
# Jalankan analisis rekursif (default)
./run.sh

# Jalankan sistem menu interaktif
./run.sh oop
```

> Pastikan Java sudah terinstall (`java -version`).

## Contoh Output

```
=== ANALISIS REKURSIF PLAYLIST ===
Jumlah lagu : 5
Total durasi : 20.35 menit
Lagu terpanjang : "Viva La Vida" - Coldplay (4.52 menit)

Daftar lagu (ditampilkan terbalik):
5. Viva La Vida
4. Yellow
3. Fix You
2. Shivers
1. Perfect

Execution Time (totalDurasi)         : 0 ms
Execution Time (tampilkanMundur)     : 1 ms
Execution Time (cariDurasiTerpanjang): 0 ms
```
