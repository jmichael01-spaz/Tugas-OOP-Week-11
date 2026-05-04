package Prompt3;
// Inheritance + Polymorphism
class TransferBank extends Pembayaran {
    @Override
    void bayar(double jumlah) {
        System.out.println("Bayar " + jumlah + " via Transfer Bank");
    }
}
