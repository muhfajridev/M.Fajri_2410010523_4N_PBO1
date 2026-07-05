// 8. INHERITANCE (Menggunakan kata kunci 'extends' untuk mewarisi sifat dari class Tiket)
public class TiketVIP extends Tiket {
    private String fasilitasFasilitas;

    public TiketVIP(String namaFilm, int hargaAsli, String fasilitasFasilitas) {
        // Memanggil constructor dari class induk (Tiket)
        super(namaFilm, hargaAsli); 
        this.fasilitasFasilitas = fasilitasFasilitas;
    }

    // 9. POLYMORPHISM OVERRIDING (Mengubah fungsi 'tampilkanInfo' milik induk sesuai kebutuhan class anak)
    @Override
    public void tampilkanInfo() {
        System.out.println("=== TIKET VIP ===");
        System.out.println("Film: " + getNamaFilm());
        // Ceritanya tiket VIP dapat potongan harga promo sebesar Rp10.000
        int hargaDiskon = getHargaAsli() - 10000; 
        System.out.println("Harga Setelah Diskon Member VIP: Rp" + hargaDiskon);
        System.out.println("Fasilitas Tambahan: " + fasilitasFasilitas);
    }
}