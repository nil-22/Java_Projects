package Uebungen.Lab;

public class Zufallszahlen {
    public static void main(String[] args){
        int n = Integer.parseInt(args[0]);
        int k = Integer.parseInt(args[1]);

        int[] Zahl = new int[k];
        for (int i = 0; i < n; i++){
            int zufallszahl = (int) (Math.random()*k);
            Zahl[zufallszahl]++;
        }
        int min = 0;
        int max = 0;
        for (int i = 1; i < Zahl.length; i++){
            if (Zahl[i] > Zahl[max]){
                max = i;
            }
            if (Zahl[i] < Zahl[min]){
                min = i;
            }
        }
         System.out.println("Seltenste Zahl: " + (min+1));
         System.out.println("Häufigste Zahl: " + (max+1));
    }
}     


