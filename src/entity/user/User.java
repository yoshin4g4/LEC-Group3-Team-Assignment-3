package entity.user;

public abstract class User {
    protected String nama;

    public User(String nama) {
        this.nama = nama;
    }

    public abstract void tampilkanAkses();
}
