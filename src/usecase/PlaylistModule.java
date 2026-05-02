package usecase;

import entity.lagu.Lagu;

public class PlaylistModule {
    private final int MAX_CAPACITY = 100;

    private Lagu[] playlist;
    private int count;

    public PlaylistModule() {
        this.playlist = new Lagu[MAX_CAPACITY];
        this.count = 0;
    }

    // Fungsi menambahkan objek Lagu ke dalam array selama kapasitas belum penuh
    public boolean addLagu(Lagu lagu) {
        if (count < MAX_CAPACITY) {
            playlist[count] = lagu;
            count++;
            return true;
        }

        return false;
    }

    // Fungsi untuk mengambil array Lagu dengan jumlah persis yang sudah tersimpan
    public Lagu[] getDaftarLagu() {
        Lagu[] currentList = new Lagu[count];
        System.arraycopy(playlist, 0, currentList, 0, count);

        return currentList;
    }

    // Fungsi pencarian Lagu secara sekuensial berdasarkan kecocokan judul
    public void searchLagu(String judul) {
        System.out.println("\n[PENCARIAN] Mencari lagu: '" + judul + "'");
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (playlist[i].getJudul().toLowerCase().contains(judul.toLowerCase())) {
                System.out.print(">>> Ditemukan: ");
                playlist[i].tampilkanInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println(">>> Lagu tidak ditemukan.");
        }
    }

    // Fungsi menghitung rata-rata dari seluruh durasi lagu di dalam array playlist
    public double calculateAverageDuration() {
        if (count == 0) {
            return 0;
        }

        double total = 0;
        for (int i = 0; i < count; i++) {
            total += playlist[i].getDurasi();
        }

        return total / count;
    }

    // ==========================================
    // FITUR ANALISIS REKURSIF
    // ==========================================
    public int getCount() {
        return this.count;
    }

    /**
     * Tujuan       : Menghitung total durasi seluruh lagu dalam playlist secara rekursif.
     * Base case    : n <= 0 → return 0 (tidak ada lagu yang tersisa untuk dihitung).
     * Rekursif     : durasi lagu ke-n ditambah hasil rekursi untuk n-1 lagu sebelumnya.
     * Kompleksitas : O(n) – fungsi dipanggil sebanyak n kali, masing-masing O(1).
     */
    public double hitungTotalDurasiRekursif(int n) {
        if (n <= 0) {
            return 0;
        }
        return playlist[n - 1].getDurasi() + hitungTotalDurasiRekursif(n - 1);
    }

    /**
     * Tujuan       : Menampilkan daftar lagu dari indeks akhir ke indeks awal (reverse traversal).
     * Base case    : index < 0 → return (tidak ada lagu yang tersisa untuk ditampilkan).
     * Rekursif     : tampilkan lagu pada posisi index, lalu panggil rekursi untuk index-1.
     * Kompleksitas : O(n) – fungsi dipanggil sebanyak n kali, satu kali per lagu.
     */
    public void tampilkanMundurRekursif(int index) {
        if (index < 0) {
            return;
        }
        System.out.println((index + 1) + ". " + playlist[index].getJudul());
        tampilkanMundurRekursif(index - 1);
    }

    /**
     * Tujuan       : Mencari nilai durasi terpanjang di antara seluruh lagu secara rekursif.
     * Base case    : index == 0 → return durasi lagu pertama (hanya satu lagu tersisa).
     * Rekursif     : bandingkan durasi lagu ke-index dengan nilai maksimum dari rekursi index-1.
     * Kompleksitas : O(n) – fungsi dipanggil sebanyak n kali, masing-masing O(1).
     */
    public double cariDurasiTerpanjangRekursif(int index) {
        if (index == 0) {
            return playlist[0].getDurasi();
        }
        return Math.max(playlist[index].getDurasi(), cariDurasiTerpanjangRekursif(index - 1));
    }

    public Lagu cariLaguBerdasarkanDurasi(double durasi) {
        for (int i = 0; i < count; i++) {
            if (playlist[i].getDurasi() == durasi) {
                return playlist[i];
            }
        }

        return null;
    }
}
