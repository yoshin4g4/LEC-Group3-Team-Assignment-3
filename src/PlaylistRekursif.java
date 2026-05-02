/*
 * NAMA KELOMPOK : Group 3 - LEC COSC6025 Data Structures and Algorithm Analysis
 * ANGGOTA       :
 *   - MUHAMMAD DHIYAUL HAQ         (2902736934)
 *   - WILLY ZAKI                   (2902744450)
 *   - IRWAN SYAH                   (2902704195)
 *   - MOCHAMMAD CHAFIEDZ AFRILIAN  (2902731800)
 *   - MOCHAMMAD IRFANSYAH          (2902715596)
 * KELAS         : LEC - COSC6025
 * TUGAS         : Kelompok ke-3 (Week 8) - Algorithmic Analysis & Recursive Functions
 */

import entity.lagu.Lagu;

public class PlaylistRekursif {

    /**
     * Tujuan       : Menghitung total durasi seluruh lagu dalam playlist secara rekursif.
     * Base case    : n <= 0 → return 0 (tidak ada lagu yang tersisa untuk dihitung).
     * Rekursif     : durasi lagu ke-n ditambah hasil rekursi untuk n-1 lagu sebelumnya.
     * Kompleksitas : O(n) – fungsi dipanggil sebanyak n kali, masing-masing O(1).
     */
    public static double totalDurasi(Lagu[] list, int n) {
        if (n <= 0) {
            return 0;
        }
        return list[n - 1].getDurasi() + totalDurasi(list, n - 1);
    }

    /**
     * Tujuan       : Menampilkan daftar lagu dari indeks akhir ke indeks awal (reverse traversal).
     * Base case    : index < 0 → return (tidak ada lagu yang tersisa untuk ditampilkan).
     * Rekursif     : tampilkan lagu pada posisi index, lalu panggil rekursi untuk index-1.
     * Kompleksitas : O(n) – fungsi dipanggil sebanyak n kali, satu kali per lagu.
     */
    public static void tampilkanMundur(Lagu[] list, int index) {
        if (index < 0) {
            return;
        }
        System.out.println((index + 1) + ". " + list[index].getJudul());
        tampilkanMundur(list, index - 1);
    }

    /**
     * Tujuan       : Mencari nilai durasi terpanjang di antara seluruh lagu secara rekursif.
     * Base case    : index == 0 → return durasi lagu pertama (hanya satu lagu tersisa).
     * Rekursif     : bandingkan durasi lagu ke-index dengan nilai maksimum dari rekursi index-1.
     * Kompleksitas : O(n) – fungsi dipanggil sebanyak n kali, masing-masing O(1).
     */
    public static double cariDurasiTerpanjang(Lagu[] list, int index) {
        if (index == 0) {
            return list[0].getDurasi();
        }
        return Math.max(list[index].getDurasi(), cariDurasiTerpanjang(list, index - 1));
    }

    // ── Helper: mencari objek Lagu berdasarkan nilai durasi (iterasi dari belakang) ──
    private static Lagu cariLaguByDurasi(Lagu[] list, double durasi) {
        for (int i = list.length - 1; i >= 0; i--) {
            if (list[i].getDurasi() == durasi) {
                return list[i];
            }
        }
        return null;
    }

    public static void main(String[] args) {
        // ── Data playlist ──────────────────────────────────────────────────────────
        Lagu[] playlist = {
            new Lagu("Perfect",      "Ed Sheeran", 4.23),
            new Lagu("Shivers",      "Ed Sheeran", 3.50),
            new Lagu("Fix You",      "Coldplay",   4.52),
            new Lagu("Yellow",       "Coldplay",   3.58),
            new Lagu("Viva La Vida", "Coldplay",   4.52)
        };
        int n = playlist.length;

        System.out.println("=== ANALISIS REKURSIF PLAYLIST ===");
        System.out.println("Jumlah lagu : " + n);

        // ── 1. Total Durasi ────────────────────────────────────────────────────────
        long startTotal = System.nanoTime();
        double total = totalDurasi(playlist, n);
        long endTotal = System.nanoTime();
        System.out.printf("Total durasi : %.2f menit%n", total);

        // ── 2. Lagu Terpanjang ─────────────────────────────────────────────────────
        long startMax = System.nanoTime();
        double maxDurasi = cariDurasiTerpanjang(playlist, n - 1);
        long endMax = System.nanoTime();

        Lagu laguTerpanjang = cariLaguByDurasi(playlist, maxDurasi);
        System.out.print("Lagu terpanjang : ");
        if (laguTerpanjang != null) {
            System.out.printf("\"%s\" - %s (%.2f menit)%n",
                    laguTerpanjang.getJudul(), laguTerpanjang.getArtis(), maxDurasi);
        }

        // ── 3. Tampilkan Mundur ────────────────────────────────────────────────────
        System.out.println("\nDaftar lagu (ditampilkan terbalik):");
        long startMundur = System.nanoTime();
        tampilkanMundur(playlist, n - 1);
        long endMundur = System.nanoTime();

        // ── Execution Time ─────────────────────────────────────────────────────────
        System.out.println("\nExecution Time (totalDurasi)         : " + (endTotal   - startTotal)  / 1_000_000 + " ms");
        System.out.println("Execution Time (tampilkanMundur)     : " + (endMundur  - startMundur) / 1_000_000 + " ms");
        System.out.println("Execution Time (cariDurasiTerpanjang): " + (endMax     - startMax)    / 1_000_000 + " ms");
    }
}
