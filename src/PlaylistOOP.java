/*
 * NAMA KELOMPOK: Group 3 / Data Structures and Algorithm Analysis
 * ANGGOTA:
 * - MUHAMMAD DHIYAUL HAQ 2902736934
 * - WILLY ZAKI 2902744450
 * - IRWAN SYAH 2902704195
 * - MOCHAMMAD CHAFIEDZ AFRILIAN 2902731800
 * - MOCHAMMAD IRFANSYAH 2902715596
 */

import entity.lagu.Lagu;
import entity.user.Admin;
import entity.user.Member;
import usecase.PlaylistModule;

import java.util.Scanner;

public class PlaylistOOP {
    // Fungsi utama program yang mengatur alur masuk aplikasi dan menu login
    public static void main(String[] args) {
        // Menginisialisasi modul utama untuk menangani playlist dan scanner untuk input
        PlaylistModule playlistModule = new PlaylistModule();
        Scanner scanner = new Scanner(System.in);

        // Initial Data
        playlistModule.addLagu(new Lagu("Perfect", "Ed Sheeran", 4.23));
        playlistModule.addLagu(new Lagu("Shivers", "Ed Sheeran", 3.50));
        playlistModule.addLagu(new Lagu("Fix You", "Coldplay", 4.52));
        playlistModule.addLagu(new Lagu("Yellow", "Coldplay", 3.58));
        playlistModule.addLagu(new Lagu("Viva La Vida", "Coldplay", 4.52));

        boolean running = true;

        System.out.println("=========================================");
        System.out.println("      SISTEM MANAJEMEN PLAYLIST          ");
        System.out.println("=========================================");

        while (running) {
            System.out.println("\nLogin sebagai:");
            System.out.println("1. Admin");
            System.out.println("2. Member");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            int pilihan = -1;
            try {
                pilihan = scanner.nextInt();
                scanner.nextLine();

                switch (pilihan) {
                    case 1:
                        handleAdminMenu(scanner, playlistModule);
                        break;
                    case 2:
                        handleMemberMenu(scanner, playlistModule);
                        break;
                    case 0:
                        running = false;
                        System.out.println("Gracefully shutdown..");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid!");
                }
            } catch (Exception e) {
                System.out.println(">>> Input harus berupa angka!");
                scanner.nextLine();
            }
        }
        scanner.close();
    }

    // Fungsi untuk menangani tampilan menu Admin dan logika menambah/melihat lagu
    private static void handleAdminMenu(Scanner scanner, PlaylistModule playlistModule) {
        // Instansiasi parameter Admin dan memanggil method (Polymorphism) untuk
        // menampilkan hak akses
        Admin admin = new Admin("Jhon Doe");
        admin.tampilkanAkses();

        boolean back = false; // Status perulangan untuk kembali ke menu login
        while (!back) {
            System.out.println("\n--- Menu Admin ---");
            System.out.println("1. Tambah Lagu");
            System.out.println("2. Lihat Semua Lagu");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");

            try {
                int opt = scanner.nextInt();
                scanner.nextLine();

                if (opt == 1) {
                    System.out.print("Judul: ");
                    String judul = scanner.nextLine();
                    System.out.print("Artis: ");
                    String artis = scanner.nextLine();

                    double durasi = 0;
                    while (true) {
                        try {
                            System.out.print("Durasi: ");
                            durasi = scanner.nextDouble();
                            scanner.nextLine();
                            break;
                        } catch (Exception e) {
                            System.out.println(">>> Input durasi harus berupa angka!");
                            scanner.nextLine();
                        }
                    }

                    playlistModule.addLagu(new Lagu(judul, artis, durasi));
                    System.out.println("Lagu berhasil ditambahkan!");
                } else if (opt == 2) {
                    showPlaylist(playlistModule);
                } else if (opt == 0) {
                    back = true;
                }
            } catch (Exception e) {
                System.out.println(">>> Input harus berupa angka!");
                scanner.nextLine();
            }
        }
    }

    // Fungsi untuk menangani tampilan menu Member serta fitur pencarian dan
    // rata-rata durasi
    private static void handleMemberMenu(Scanner scanner, PlaylistModule playlistModule) {
        // Instansiasi parameter Member dan memanggil method (Polymorphism) untuk
        // menampilkan hak akses
        Member member = new Member("Jane Doe");
        member.tampilkanAkses();

        boolean back = false; // Status perulangan untuk kembali ke menu login
        while (!back) {
            System.out.println("\n--- Menu Member ---");
            System.out.println("1. Lihat Semua Lagu");
            System.out.println("2. Cari Lagu");
            System.out.println("3. Rata-rata Durasi");
            System.out.println("4. [REKURSIF] Analisis Playlist");
            System.out.println("0. Kembali");
            System.out.print("Pilih: ");

            try {
                int opt = scanner.nextInt();
                scanner.nextLine();

                int count = playlistModule.getCount(); // Mengambil jumlah data real-time

                if (opt == 1) {
                    showPlaylist(playlistModule);
                } else if (opt == 2) {
                    System.out.print("Masukkan judul judul: ");
                    String keyword = scanner.nextLine();
                    playlistModule.searchLagu(keyword);
                } else if (opt == 3) {
                    double avg = playlistModule.calculateAverageDuration();
                    System.out.printf("Rata-rata durasi: %.2f menit\n", avg);
                } else if (opt == 4) {
                    if (count == 0) {
                        System.out.println("Playlist kosong.");
                    } else {
                        System.out.println("\n=== ANALISIS REKURSIF PLAYLIST ===");
                        System.out.println("Jumlah lagu : " + count);

                        long startTotal = System.nanoTime();
                        double total = playlistModule.hitungTotalDurasiRekursif(count);
                        long endTotal = System.nanoTime();
                        System.out.printf("Total durasi : %.2f menit\n", total);

                        long startMax = System.nanoTime();
                        double maxDurasi = playlistModule.cariDurasiTerpanjangRekursif(count - 1);
                        long endMax = System.nanoTime();

                        Lagu laguTerpanjang = playlistModule.cariLaguBerdasarkanDurasi(maxDurasi);
                        System.out.print("Lagu terpanjang : ");
                        if (laguTerpanjang != null) {
                            System.out.print("\"" + laguTerpanjang.getJudul() + "\" - " + laguTerpanjang.getArtis()
                                    + " (" + maxDurasi + " menit)\n");
                        } else {
                            System.out.println(maxDurasi + " menit");
                        }

                        System.out.println("\nDaftar lagu (ditampilkan terbalik):");
                        long startMundur = System.nanoTime();
                        playlistModule.tampilkanMundurRekursif(count - 1);
                        long endMundur = System.nanoTime();

                        System.out.println("\nExecution Time (totalDurasi): " + (endTotal - startTotal) / 1_000_000 + " ms");
                        System.out.println("Execution Time (tampilkanMundur): " + (endMundur - startMundur) / 1_000_000 + " ms");
                        System.out.println("Execution Time (cariDurasiTerpanjang): " + (endMax - startMax) / 1_000_000 + " ms");
                    }
                } else if (opt == 0) {
                    back = true;
                } else {
                    System.out.println("Pilihan tidak valid!");
                }
            } catch (Exception e) {
                System.out.println(">>> Input harus berupa angka!");
                scanner.nextLine();
            }
        }
    }

    // Fungsi iterasi untuk mencetak seluruh urutan objek Lagu di dalam array
    // playlist
    private static void showPlaylist(PlaylistModule playlistModule) {
        // Mengambil array kumpulan Lagu yang sudah tersimpan pada modul playlist
        Lagu[] list = playlistModule.getDaftarLagu();
        System.out.println("\n--- DAFTAR LAGU ---");

        if (list.length == 0) {
            System.out.println("Playlist kosong.");
            return;
        }

        for (int i = 0; i < list.length; i++) {
            System.out.print((i + 1) + ". ");
            list[i].tampilkanInfo();
        }
    }
}
