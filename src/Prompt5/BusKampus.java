package Prompt5;
class BusKampus extends Kendaraan {
    int kapasitas;

    BusKampus(String nama, int kecepatan, int kapasitas) {
        super(nama, kecepatan);
        this.kapasitas = kapasitas;
    }

    @Override
    void bergerak() {
        System.out.println(nama + " berjalan mengangkut mahasiswa.");
    }

    @Override
    void info() {
        System.out.println("Bus Kampus: " + nama +
                ", Kecepatan: " + kecepatan +
                ", Kapasitas: " + kapasitas);
    }
}