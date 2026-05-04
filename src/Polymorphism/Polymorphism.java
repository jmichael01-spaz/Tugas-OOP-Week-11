package Polymorphism;

public class Polymorphism {
    public static void main(String[] args) {
        Hewan h;
        Hewan a;

        h = new Kucing();
        h.suara(); // Meong

        a = new Anjing();
        a.suara(); // Guk guk
    }
}