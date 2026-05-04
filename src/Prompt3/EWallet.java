package Prompt3;

class EWallet extends Pembayaran {
    @Override
    void bayar(double jumlah) {
        System.out.println("Bayar " + jumlah + " via E-Wallet");
    }
}
