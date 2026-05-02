package entity.user;

public class Admin extends User {
    public Admin(String nama) {
        super(nama);
    }

    @Override
    public void tampilkanAkses() {
        System.out.println("\n--- MODE ADMIN: " + this.nama + " ---");
        System.out.println("Hak Akses: Menambah lagu, Melihat daftar lagu.");
    }
}
