package Uebungen.Lab;

public class arraymin {
    public static void main(String[] args) {
        int[][] a = {{1 ,4, 6},{ 5, 2, 0},{8, 4, 1}};
        int [] reihen = {0, 1, 2};

        for (int wert : reihen) {
            int min = a[wert][0];

            for (int i = 1; i < a[wert].length; ++i) {
                if (min > a[wert][i]) {
                    min = a[wert][i];
                }
            } System.out.println(min);
        }
    }
}
