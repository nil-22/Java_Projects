public class tribonaccifor {

    public static int tr(int n) {
        if(n < 0) System.exit(0);
        if(n == 0 || n == 1) return 0;
        if(n == 2) return 1;

        int t0 = 0, t1 = 0, t2 = 1;
        int t = 0;
        for(int i = 3; i <= n; i++) {
            t = t0 + t1 + t2;
            t0 = t1;
            t1 = t2;
            t2 = t;
        }
        return t;
    }

    public static void main(String[] args) {
        int n = 8;
        System.out.println(tr(n)); 
    }
}
