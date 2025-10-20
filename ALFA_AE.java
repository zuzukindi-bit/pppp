package ALFA_AE;

class Mobil {
    String merk;
    String model;
    int tahunPembuatan;

    // Method untuk menampilkan informasi mobil
    void infoMobil() {
        System.out.println("Merk: " + merk);
        System.out.println("Model: " + model);
        System.out.println("Tahun Pembuatan: " + tahunPembuatan);
        System.out.println(); // Tambahan baris kosong agar output rapi
    }
}

public class ALFA_AE {
    public static void main(String[] args) {
        // Membuat objek mobil1 dari class Mobil
        Mobil mobil1 = new Mobil();
        mobil1.merk = "Ferrari";
        mobil1.model = "F8 Tributo";
        mobil1.tahunPembuatan = 2020;

        Mobil mobil2 = new Mobil();
        mobil2.merk = "Honda";
        mobil2.model = "Brio";
        mobil2.tahunPembuatan = 2013;

        // Menampilkan informasi mobil
        mobil1.infoMobil();
        mobil2.infoMobil();
    }
}