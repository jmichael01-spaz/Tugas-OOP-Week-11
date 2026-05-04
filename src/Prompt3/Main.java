package Prompt3;

public class Main {
    public static void main(String[] args) {

        // Polymorphism
        Pembayaran p;

        p = new TransferBank();
        p.bayar(100000);

        p = new EWallet();
        p.bayar(50000);

        // Anonymous Class
        Pembayaran cash = new Pembayaran() {
            @Override
            void bayar(double jumlah) {
                System.out.println("Bayar " + jumlah + " secara Cash");
            }
        };

        cash.bayar(20000);
    }
}
