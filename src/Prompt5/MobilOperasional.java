package Prompt5;
class MobilOperasional extends Kendaraan {
    String bagian;

    MobilOperasional(String nama, int kecepatan, String bagian) {
        super(nama, kecepatan);
        this.bagian = bagian;
    }

    @Override
    void bergerak() {
        System.out.println(nama + " digunakan untuk operasional kampus.");
    }

    @Override
    void info() {
        System.out.println("Mobil Operasional: " + nama +
                ", Kecepatan: " + kecepatan +
                ", Bagian: " + bagian);
    }
}