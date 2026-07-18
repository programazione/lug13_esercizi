package attoriPreferiti;

public class AttoriPreferitiTest {
    public static void main(String[] args) {
        AttoriPreferiti mieiAttori = new AttoriPreferiti();

        mieiAttori.lista.add("Viola Davis");
        mieiAttori.lista.add("Keanu Reeves");
        mieiAttori.lista.add("Alpacino");

        System.out.println(" *** Lista iniziale ***");
        System.out.println("");
        mieiAttori.stampaLista();

        mieiAttori.lista.remove(1);
        mieiAttori.lista.add(2, "Keanu Reeves");

        System.out.println(" *** Lista dopo lo spostamento *** ");
        System.out.println("");
        mieiAttori.stampaLista();
    }
}