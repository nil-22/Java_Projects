public class GeburtstagsParadoxon {
    public static void main(String[] args) {
        int tage = 365;
        int personen = 0;

        boolean[] geburtstag = new boolean[tage];

        while (true) {
            personen++;
            int gebdatum = (int)(Math.random() * tage);

            if (geburtstag[gebdatum]) {
                break;

                geburtstag[gebdatum] = true;
            }
        } System.out.print("Personen: " + personen);
    }
}