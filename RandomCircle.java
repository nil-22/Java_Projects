public class RandomCircle {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]);
        double r = Double.parseDouble(args[1]);

        StdDraw.setXscale(0, 1);
        StdDraw.setYscale(0, 1);

        for (int i = 0; i <= n; ++i) {
            StdDraw.circle(Math.random(), Math.random(), r);
        }
    }
}
