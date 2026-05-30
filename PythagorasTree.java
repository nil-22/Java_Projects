import java.util.Random;
/**
 * @authoren:Aigin Baghbani, Nil Parlak, Abdullah Al Agha;
 * @version 1.0 4/1/2026
 *  Zeichnet einen Pythagoras-Baum(Fraktal) mit rekursiv erzeugten Quadraten.
 * Auf der oberen Kante jedes Quadrats wird ein rechtwinkliges Dreieck aufgebaut,
 * dessen Winkel a zufällig im Bereich [pi/6, pi/3) gewählt wird. Auf den beiden Katheten 
 * werden anschließend wieder Quadrate konstruiert.
 */

public class PythagorasTree {
    /**Zufallszahlengenerator für die Winkelwahl. */
    private static final Random RNG = new Random();
    /** Programmeinstieg. Liest die Rekursionstiefe n aus den Kommandozeilenargumenten,
     * initialisiert die zeichenfläche und startet den Baum mit einem Startquadrat.
     * 
     * @param args Kommandozeilenargumente; args[0] kann n (Rekursionstiefe) enthalten.
     */
    public static void main(String[]args){
        int n =12;
        if(args.length>0){
            try{
                n= Integer.parseInt(args[0]);
            } catch(NumberFormatException ignored){
            }
        }
        if(n<0) n=0;
        // Zeichenfläche
        StdDraw.setCanvasSize(900,900);
        StdDraw.setXscale(0.0,1.0);
        StdDraw.setYscale(0.0,1.0);
        StdDraw.clear();
        StdDraw.enableDoubleBuffering();
        // Startkante( untere Kante des Stamm-Quadrats)
        double ax =0.45, ay= 0.05;
        double bx =0.55, by= 0.05;
        // für die Startkante wählen wir " links" als Außenrichtung ( bei horizontaler Kante :nach oben)
        drawTree(ax,ay,bx,by, n, true);
        StdDraw.show();
    }  
    /**
     * Zeichnet rekursiv den Pythagoras-Baum ausgehend von einer Basis-Kante AB,
     * auf der ein Quadrat konstruiert wird.
     * 
     * @param ax x-Koordinate von A (Startpunkt der Basis-Kante) 
     * @param ay y-Koordinate von A (Startpunkt der Basis-Kante) 
     * @param bx x-Koordinate von B (Endpunkt der Basis-Kante)
     * @param by y-Koordinate von B (Endpunkt der Basis-Kante)
     * @param depth verbleibende Rekursionstiefe (0=> nur aktuelles Quadrat, keine Kinder)
     * @param outwardLeft true, wenn das Quadrat links von AB( in Richtung A-> B) liegen soll;sonst rechts
     */ 
    private static void drawTree(double ax, double ay, double bx, double by, int depth, boolean outwardLeft) {
        // Quadrat auf AB zeichnen und obere Kante (L,R) erhalten.
        double [][] top =drawSquare(ax, ay, bx, by, outwardLeft);
        double lx =top[0][0], ly = top[0][1];
        double rx = top[1][0], ry= top[1][1];
        if(depth==0) return;
        // Zufälliger Winkel a in [pi/6, pi/3)
        double alpha = randomAlpha();
        // Apex p des Rechtwinkligen Dreiecks über der Hypotenuse LR
        double[]p = computeRightTriangleApex(lx, ly, rx, ry, alpha);
        double px = p[0], py= p[1];
        // Dreieckskanten zeichnen (LR ist bereits obere Quadratkante)
        drawLine(lx, ly, px, py);
        drawLine(px, py, rx, ry);
        // Kind 1: Quadrat auf Kathete LP ( Außen = gegenüber vom Punkt R)
        boolean out1 = outwardOppositeThirdPoint(lx, ly, px, py, rx, ry);
        drawTree(lx, ly, px, py, depth-1, out1);
         // Kind 2: Quadrat auf Kathete PR ( außen = gegenüber vom Punkt L)
        boolean out2 = outwardOppositeThirdPoint(px, py, rx, ry, lx, ly);
        drawTree(px, py, rx, ry, depth-1, out2);
    }
    /**
     * Zeichnen ein Quadrat, dessen Basis-Kante von A nach B verläuft.
     * 
     * @param ax x-Koordinate von A
     * @param ay y-Koordinate von A
     * @param bx x-Koordinate von B
     * @param by y-Koordinate von B
     * @return obere Kante als zwei Punkte {{Lx,Ly},{Rx,Ry}} (L über A, R über B)
     */
    private static double[][]drawSquare(double ax, double ay, double bx, double by, boolean outwardLeft){
        double dx = bx-ax;
        double dy = by-ay;
        double nx = -dy;
        double ny = dx;
        if(!outwardLeft){
            // falls nach rechts gebaut werden soll, normale Umdrehen.
            nx =-nx;
            ny = -ny;
        }
        // obere Punkte der Quadrats
        double lx = ax + nx;
        double ly = ay + ny;
        double rx = bx + nx;
        double ry = by+ ny;
        //Quadrat-Kanten zeichnen
        drawLine(ax, ay, bx, by);
        drawLine(bx, by, rx, ry);
        drawLine(rx, ry, lx, ly);
        drawLine(lx, ly, ax, ay);
        return new double[][]{{lx,ly},{rx,ry}};
        
    }
    /**
     * Berechnet den Apex P eines Rechtwinkligen Dreiecks, dessen Hypotenuse die Strecke LR ist,
     * Wobei der Winkel a am Punkt L zwischen Ankathete (LP) und Hypotenuse (LR) liegt.
     * Es gielt dann: |LP| = |LR| * cos(a) und |PR|} =|LR| *sin(a).
     * 
     * @param lx x-Koordinate von L (linker Punkt der Hypotenuse)
     * @param ly y-Koordinate von L
     * @param rx x-Koordinate von R (rechter Punkt der Hypotenuse)
     * @param ry y-Koordinate von R
     * @param alpha Winkel a in Bogenmaß (pi/6 <= a< pi/3)
     * @return Apex-Punkt P als Array {px, py}
     */
    private static double[] computeRightTriangleApex(double lx, double ly, double rx, double ry,double alpha){
        // Hypotenusenvektor v = R-L
        double vx = rx-lx;
        double vy = ry -ly;
       // Länge der Hzpotenuse
        double c =Math.hypot(vx,vy);
        if(c==0.0) return new double[]{lx, ly};
        // Einheitsvektor entlang LR
        double ux = vx/c;
        double uy = vy/c;
        // Länge der Ankathete a
        double a = c* Math.cos(alpha);
        // Richtung von LP : um +alpha drehen (zu "links" von LR)
        double[]dir = rotate( ux, uy, alpha);
        double px = lx+dir[0]*a;
        double py = ly+dir[1]*a;
        return new double[]{px,py};
    }
    /**
     * Rotiert einen 2D-Vektor (x,y) um den Winkel angle (Bogenmaß) gegen den Uhrzeigersinn.
     * 
     * @param x x-Komponente des Vektors
     * @param y y-Komponente des Vektors
     * @param angle Rotationswinkel im Bogenmaß
     * @return rotierten Vektor als Array{x', y'}
     */
    private static double[] rotate(double x, double y, double angle){
        double ca =Math.cos(angle);
        double sa = Math.sin(angle);
        double xr = x* ca -y* sa;
        double yr = x* sa +y*ca;
        return new double[]{xr, yr};

    } 
    /**
     * Bestimmt die Quadrat-Außenrichtung für eine Kante AB so,
     * dass das Quadrat auf der Seite liegt, die dem Punkt C (Dreiecks-Gegenpunkt) gegenüber liegt.
     * 
     * @param ax x-Koordinate von A
     * @param ay y-Koordinate von A
     * @param bx x-Koordinate von B
     * @param by y-Koordinate von B
     * @param cx x-Koordinate von C
     * @param cy y-koordinate von C
     * @return true, wenn das Quadrat links von A->B liegen soll, sonst false
     */
    private static boolean outwardOppositeThirdPoint(double ax, double ay, double bx, double by, double cx, double cy){
        // Kreuzprodukt (A-B) *(C-A):>0 => C liegt links von A->B
        double cross = (bx-ax)*(cy-ay) -(by-ay)*(cx -ax);
        return cross<0;
    }
    //**
    // erzeugt einen zufälligen Winkel  a im Bereich [pi/6,pi/3).
    // @return Zufallswinkel a in Bogenmaß */
    private static double randomAlpha(){
        double min =Math.PI / 6.0;
        double max = Math.PI/3.0;
        return min+ RNG.nextDouble() *(max-min);
    }
    /**
     * Zeichnet eine Linie mit {@link StdDraw#line (double, double, double, double)}.
     * 
     * @param x0 x-Koordinate Startpunkt
     * @param y0 y-Koordinate Startpunkt
     * @param x1 x-Koordinate Endpunkt
     * @param y1 y-Koordinate Endpunkt
     */
    private static void drawLine(double x0, double y0, double x1, double y1){
        StdDraw.line(x0, y0, x1, y1);
    }

    
}
