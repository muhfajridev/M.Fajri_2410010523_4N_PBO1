# Proyek Akhir Pemrograman Berbasis Objek 1

# Aplikasi Pengolahan Data Pemesanan Tiket Bioskop

---

## Deskripsi

Aplikasi ini merupakan program sederhana untuk melakukan pemesanan tiket bioskop menggunakan bahasa pemrograman Java.

Program menerima input berupa:

- Pilihan film
- Status keanggotaan (Member VIP atau bukan)

Kemudian program akan menampilkan struk tiket yang berisi:

- Nama film
- Harga asli
- Diskon (khusus Member VIP)
- Harga setelah diskon
- Status Member
- Fasilitas tambahan

Program ini menerapkan konsep-konsep Pemrograman Berorientasi Objek (OOP), yaitu:

- Class
- Object
- Atribut
- Constructor
- Mutator (Setter)
- Accessor (Getter)
- Encapsulation
- Inheritance
- Polymorphism (Overriding)
- Seleksi
- Perulangan
- Input Output (IO)
- Array
- Error Handling

---

# Struktur Project

```
ProjectBioskop
│
├── Tiket.java
├── TiketVIP.java
└── Main.java
```

---

# Source Code

## 1. Tiket.java

```java
public class Tiket {

    // Encapsulation
    private String namaFilm;
    private int hargaAsli;

    // Constructor
    public Tiket(String namaFilm, int hargaAsli) {
        this.namaFilm = namaFilm;
        this.hargaAsli = hargaAsli;
    }

    // Mutator (Setter)
    public void setNamaFilm(String namaFilm) {
        this.namaFilm = namaFilm;
    }

    public void setHargaAsli(int hargaAsli) {
        this.hargaAsli = hargaAsli;
    }

    // Accessor (Getter)
    public String getNamaFilm() {
        return namaFilm;
    }

    public int getHargaAsli() {
        return hargaAsli;
    }

    // Method
    public void tampilkanInfo() {
        System.out.println("Nama Film : " + namaFilm);
        System.out.println("Harga Tiket : Rp " + hargaAsli);
    }
}
```

---

## 2. TiketVIP.java

```java
public class TiketVIP extends Tiket {

    private String fasilitas;

    public TiketVIP(String namaFilm, int hargaAsli, String fasilitas) {
        super(namaFilm, hargaAsli);
        this.fasilitas = fasilitas;
    }

    @Override
    public void tampilkanInfo() {

        int diskon = getHargaAsli() * 20 / 100;
        int total = getHargaAsli() - diskon;

        System.out.println("===== STRUK TIKET BIOSKOP =====");
        System.out.println("Nama Film       : " + getNamaFilm());
        System.out.println("Harga Asli      : Rp " + getHargaAsli());
        System.out.println("Diskon Member   : Rp " + diskon);
        System.out.println("Total Bayar     : Rp " + total);
        System.out.println("Status          : MEMBER VIP");
        System.out.println("Fasilitas       : " + fasilitas);
    }
}
```

---

## 3. Main.java

```java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] daftarFilm = {
            "Avengers: Endgame",
            "Spiderman: No Way Home",
            "Hantu Kamar 13"
        };

        int pilihan = 0;

        System.out.println("===== DAFTAR FILM =====");

        for (int i = 0; i < daftarFilm.length; i++) {
            System.out.println((i + 1) + ". " + daftarFilm[i]);
        }

        try {

            System.out.print("\nPilih Film (1-3): ");
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan < 1 || pilihan > daftarFilm.length) {
                System.out.println("Pilihan film tidak tersedia.");
                return;
            }

            System.out.print("Apakah Anda Member VIP? (ya/tidak): ");
            String statusMember = input.nextLine();

            String filmDipilih = daftarFilm[pilihan - 1];

            if (statusMember.equalsIgnoreCase("ya")) {

                TiketVIP tiketKu = new TiketVIP(
                        filmDipilih,
                        50000,
                        "Kursi Sofa Empuk + Popcorn Gratis"
                );

                tiketKu.tampilkanInfo();

            } else {

                Tiket tiketKu = new Tiket(filmDipilih, 50000);

                System.out.println("\n===== STRUK TIKET BIOSKOP =====");
                tiketKu.tampilkanInfo();
                System.out.println("Status          : REGULER");
                System.out.println("Fasilitas       : Kursi Standar");

            }

        } catch (Exception e) {

            System.out.println("Terjadi Kesalahan!");
            System.out.println("Masukkan angka saja untuk pilihan film.");

        }

        input.close();
    }
}
```

---

# Penjelasan Konsep OOP

## 1. Class

Class merupakan blueprint atau cetakan untuk membuat objek.

Contoh:

```java
public class Tiket { }

public class TiketVIP extends Tiket { }

public class Main { }
```

---

## 2. Object

Object merupakan hasil instansiasi dari sebuah class.

Contoh:

```java
Tiket tiketKu = new Tiket(filmDipilih, 50000);

TiketVIP tiketKu = new TiketVIP(
    filmDipilih,
    50000,
    "Kursi Sofa Empuk + Popcorn Gratis"
);
```

---

## 3. Atribut

Atribut adalah variabel yang dimiliki oleh class.

Contoh:

```java
private String namaFilm;
private int hargaAsli;
private String fasilitas;
```

---

## 4. Constructor

Constructor dijalankan saat objek pertama kali dibuat.

Contoh:

```java
public Tiket(String namaFilm, int hargaAsli) {
    this.namaFilm = namaFilm;
    this.hargaAsli = hargaAsli;
}
```

---

## 5. Mutator (Setter)

Setter digunakan untuk mengubah nilai atribut.

Contoh:

```java
public void setNamaFilm(String namaFilm) {
    this.namaFilm = namaFilm;
}
```

---

## 6. Accessor (Getter)

Getter digunakan untuk mengambil nilai atribut.

Contoh:

```java
public String getNamaFilm() {
    return namaFilm;
}
```

---

## 7. Encapsulation

Encapsulation dilakukan dengan membuat atribut menjadi `private`.

Contoh:

```java
private String namaFilm;
private int hargaAsli;
```

---

## 8. Inheritance

Inheritance merupakan pewarisan dari class induk ke class anak.

Contoh:

```java
public class TiketVIP extends Tiket
```

---

## 9. Polymorphism (Overriding)

Method pada class induk ditulis ulang pada class anak.

Contoh:

```java
@Override
public void tampilkanInfo() {

}
```

---

## 10. Seleksi

Menggunakan percabangan `if-else`.

Contoh:

```java
if (statusMember.equalsIgnoreCase("ya")) {

} else {

}
```

---

## 11. Perulangan

Menggunakan `for` untuk menampilkan daftar film.

Contoh:

```java
for (int i = 0; i < daftarFilm.length; i++) {
    System.out.println((i + 1) + ". " + daftarFilm[i]);
}
```

---

## 12. Input Output (IO)

Menggunakan Scanner sebagai input dan System.out.println sebagai output.

Contoh:

```java
Scanner input = new Scanner(System.in);
```

---

## 13. Array

Array digunakan untuk menyimpan daftar film.

Contoh:

```java
String[] daftarFilm = {
    "Avengers: Endgame",
    "Spiderman: No Way Home",
    "Hantu Kamar 13"
};
```

---

## 14. Error Handling

Menggunakan `try-catch` agar program tidak berhenti ketika input salah.

Contoh:

```java
try {

    pilihan = input.nextInt();

} catch (Exception e) {

    System.out.println("Masukkan angka saja!");

}
```

---

# Usulan Nilai

| No | Materi | Nilai |
|----|------------------------|------:|
| 1 | Class | 5 |
| 2 | Object | 5 |
| 3 | Atribut | 5 |
| 4 | Constructor | 5 |
| 5 | Mutator | 5 |
| 6 | Accessor | 5 |
| 7 | Encapsulation | 5 |
| 8 | Inheritance | 5 |
| 9 | Polymorphism | 10 |
| 10 | Seleksi | 5 |
| 11 | Perulangan | 5 |
| 12 | Input Output Sederhana | 10 |
| 13 | Array | 15 |
| 14 | Error Handling | 15 |
| **Total** | | **100** |

---

# Pembuat

**Nama** : M.Fajri

**NPM** : 2410010523

**Kelas** : 4N Reguler BJM