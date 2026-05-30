public class tribonacci {
    
    public static int tr(int n) {

        if(n < 0) 
            System.exit(0);
        if(n == 0 || n == 1) 
            return 0;
        if(n == 2) 
            return 1;
         else 
            return tr(n-1) + tr(n-2) + tr(n-3);
    } 
    
    public static void main(String[] args){
        int n = 9;
        System.out.println(tr(n));
    }
    
}
