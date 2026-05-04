package Prompt5;
abstract class Kendaraan {
    String nama;
    int kecepatan;

    // Constructor
    Kendaraan(String nama, int kecepatan) {
        this.nama = nama;
        this.kecepatan = kecepatan;
    }

    // Method abstract
    abstract void bergerak();
    abstract void info();
}