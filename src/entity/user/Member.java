package entity.user;

public class Member extends User {
    public Member(String nama) {
        super(nama);
    }

    @Override
    public void tampilkanAkses() {
        System.out.println("\n--- MODE MEMBER: " + this.nama + " ---");
        System.out.println("Hak Akses: Melihat daftar, Mencari lagu, Statistik durasi, Analisis Rekursif.");
    }
}
