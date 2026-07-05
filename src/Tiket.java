// 1. Ini adalah CLASS (Cetakan untuk membuat objek tiket)
public class Tiket {
    // 3. ATRIBUT (Data yang dimiliki oleh tiket)
    // 7. ENCAPSULATION (Menggunakan 'private' agar data tidak bisa diubah sembarangan dari luar)
    private String namaFilm;
    private int hargaAsli;

    // 4. CONSTRUCTOR (Fungsi yang otomatis jalan saat kita membuat objek tiket baru)
    public Tiket(String namaFilm, int hargaAsli) {
        this.namaFilm = namaFilm;
        this.hargaAsli = hargaAsli;
    }

    // 6. ACCESSOR / GETTER (Fungsi untuk mengambil data yang di-private tadi)
    public String getNamaFilm() {
        return namaFilm;
    }

    public int getHargaAsli() {
        return hargaAsli;
    }

    // 5. MUTATOR / SETTER (Fungsi untuk mengubah data jika diperlukan di kemudian hari)
    public void setNamaFilm(String namaFilm) {
        this.namaFilm = namaFilm;
    }

    public void setHargaAsli(int hargaAsli) {
        this.hargaAsli = hargaAsli;
    }

    // 9. POLYMORPHISM (Metode awal yang nanti akan diubah perilakunya di class anak)
    public void tampilkanInfo() {
        System.out.println("Film: " + namaFilm);
        System.out.println("Harga Tiket: Rp" + hargaAsli);
    }
}