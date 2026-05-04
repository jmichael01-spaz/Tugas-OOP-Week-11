package Prompt5;

public class Main {
    public static void main(String[] args) {

        // Membuat objek
        Kendaraan k1 = new BusKampus("Bus A", 40, 30);
        Kendaraan k2 = new MobilOperasional("Mobil B", 60, "Administrasi");
        Kendaraan k3 = new SepedaListrik("Sepeda C", 25, 80);

        // Anonymous class
        Kendaraan k4 = new Kendaraan("Skuter Kampus", 20) {
            @Override
            void bergerak() {
                System.out.println(nama + " berjalan santai di dalam kampus.");
            }

            @Override
            void info() {
                System.out.println("Kendaraan tambahan: " + nama +
                        ", Kecepatan: " + kecepatan);
            }
        };

        // Array polymorphism
        Kendaraan[] daftar = {k1, k2, k3, k4};

        // Loop
        for (Kendaraan k : daftar) {
            k.bergerak();
            k.info();
            System.out.println("-------------------");
        }
    }
}