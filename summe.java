public class summe {
    public static void main(String[] args) {
        System.out.print("Bitte geben Sie die zu summierenden Zahlen an: ");
        
        int summe = 0;

        while (!StdIn.isEmpty()) {
            int eingabe = StdIn.readInt();
            summe += eingabe;
        }
    System.out.print("Die Summe der Eingaben ist: " + summe);
    } 
}
