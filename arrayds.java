package Uebungen.Lab;

public class arrayds {
    public static void main(String[] args) {
        int [][] a = {{1 ,4, 6},{ 5, 2, 0},{8, 4, 1}};
        int[] reihe = {0, 1, 2};

        for (int wert : reihe) {
            int summe = 0;

            for (int i = 0; i < a[wert].length; ++i) {
                summe += a[wert][i];
            }
            int durchschnitt = summe / a[wert].length;
            System.out.println(durchschnitt);
        }
    }
}
