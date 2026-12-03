import java.math.BigInteger;

public class Fibonacci100 {
    public static void main(String[] args) {
        int n = 100;
        BigInteger a = BigInteger.ZERO;
        BigInteger b = BigInteger.ONE;

        System.out.println("The first " + n + " Fibonacci numbers:");
        
        for (int i = 1; i <= n; i++) {
            System.out.println(i + ": " + a);
            
            // Calculate the next Fibonacci number
            BigInteger next = a.add(b);
            a = b;
            b = next;
        }
    }
}