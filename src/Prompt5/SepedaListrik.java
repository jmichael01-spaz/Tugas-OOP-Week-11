package Prompt5;
class SepedaListrik extends Kendaraan {
    int baterai;

    SepedaListrik(String nama, int kecepatan, int baterai) {
        super(nama, kecepatan);
        this.baterai = baterai;
    }

    @Override
    void bergerak() {
        System.out.println(nama + " berjalan dengan tenaga listrik.");
    }

    @Override
    void info() {
        System.out.println("Sepeda Listrik: " + nama +
                ", Kecepatan: " + kecepatan +
                ", Baterai: " + baterai + "%");
    }
}