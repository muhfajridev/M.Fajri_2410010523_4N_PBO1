import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 12. IO SEDERHANA (Menggunakan System.in agar bisa membaca ketikan keyboard)
        Scanner input = new Scanner(System.in); 
        
        // 13. ARRAY (Menyimpan daftar nama film)
        String[] daftarFilm = {"Avengers: Endgame", "Spiderman: No Way Home", "Hantu Kamar 13"};

        System.out.println("=== BIOSKOP UNISKA JAYA ===");
        System.out.println("Pilihan film yang tersedia saat ini:");
        
        // 11. PERULANGAN / LOOPING
        for (int i = 0; i < daftarFilm.length; i++) {
            System.out.println((i + 1) + ". " + daftarFilm[i]);
        }

        int pilihan = 0;
        
        // 14. ERROR HANDLING
        try {
            System.out.print("\nPilih nomor film (1-3): ");
            pilihan = input.nextInt();
            
            // 10. SELEKSI / IF-ELSE
            if (pilihan < 1 || pilihan > 3) {
                System.out.println("Maaf, pilihan film tersebut tidak ada.");
                return; 
            }
            
        } catch (Exception e) {
            System.out.println("Terjadi Kesalahan: Tolong masukkan angka saja, jangan huruf!");
            return; 
        }

        // Mengambil film yang dipilih dari array
        String filmDipilih = daftarFilm[pilihan - 1];
        
        System.out.print("Apakah Anda member VIP? (ya/tidak): ");
        String statusMember = input.next();

        System.out.println("\n--- TIKET ANDA BERHASIL DICETAK ---");
        
        // 10. SELEKSI & 2. OBJECT
        if (statusMember.equalsIgnoreCase("ya")) {
            TiketVIP tiketKu = new TiketVIP(filmDipilih, 50000, "Kursi Sofa Empuk + Popcorn Gratis");
            tiketKu.tampilkanInfo(); 
        } else {
            Tiket tiketKu = new Tiket(filmDipilih, 50000);
            tiketKu.tampilkanInfo(); 
        }
    }
}