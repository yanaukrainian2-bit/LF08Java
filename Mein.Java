public class Main{
    public static void main(String[] args) {

        // out -> ist der Standart Ausgabestrom
        // println -> gibt Wert/Text us und beendet die Zeile
        System.out.println("Hallo Welt!");


        // Mehrere Anweisungen = SEQUENZ
        System.out.println("Java ist ein Hund!");
        System.out.println("Root ist eine Katze!");
        System.out.println("Loop ist ein Hamster!");


        // PRINT und PRINTLN
        // print beendet die Zeile NICHT automatisch
        System.out.print("Name: ");
        //println beendet die Zeile nach der Ausgabe
        System.out.println("Root");


        // LEERZEILEN und LESBARKEIT
        // Ein leere println Anweisung beendet die aktuelle Zeile und es entsteht eine Leerzeile
        System.out.println();
        System.out.println("==============================");
        System.out.println("       TIERHEIM - NEWS       ");
        System.out.println("==============================");
        System.out.println("Root wurde vom Server entfernt");
    }
}