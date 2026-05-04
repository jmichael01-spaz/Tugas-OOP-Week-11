package Anonymous;

abstract class Hewan {
    abstract void suara();
}

public class Anonymous {
    public static void main(String[] args) {
        Hewan h = new Hewan() {
            void suara() {
                System.out.println("Suara dari anonymous class");
            }
        };

        h.suara();
    }
}