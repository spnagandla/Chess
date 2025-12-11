public class Solution {

    public static void main(String[] args) {
        System.out.println(fib(7));
        System.out.println(fib(0));
        System.out.println(fib(1));
        System.out.println(fib(-1));


    }
    //0 1 1 2 3 5 8 13 21 ...
    public static int fib(int n){
        if(n < 0) throw new IllegalArgumentException("n cannot be -ve");
        if(n <= 1) return n;
//        int a = 0, b = 1;
//        for(int i = 2; i <= n; i++){
//            int temp = a + b;
//            a = b;
//            b = temp;
//        }
//        return b;
        return fib(n - 1) + fib(n - 2);

    }
}
