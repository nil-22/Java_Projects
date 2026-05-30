public class tictactoe {
    public static void main(String[] args) {
        char[][] spielfeld = new char[3][3];
        int n = StdIn.readInt();

        for (int i = 0; i < n; i++) {
            int zeile = StdIn.readInt();
            int spalte = StdIn.readInt();
            
            StdIn.readChar();
            char zeichen = StdIn.readChar();

            spielfeld[zeile][spalte] = zeichen;
        }
        StdDraw.setXscale(0.0, 3.0);
        StdDraw.setYscale(0.0, 3.0);

        for (int zeile = 0; zeile < 3; zeile++) {
            for (int spalte = 0; spalte < 3; spalte++) {
                int x = spalte;
                int y = 2 - zeile;

                StdDraw.square(x + 0.5, y + 0.5, 0.5);

                if (spielfeld[zeile][spalte] == 'x') {
                    StdDraw.line(x, y, x + 1, y + 1);
                    StdDraw.line(x + 1, y, x, y + 1);
                } else if (spielfeld[zeile][spalte] == 'o') {
                    StdDraw.circle(x + 0.5, y + 0.5, 0.45);
                }
            }
        }
    }
}
