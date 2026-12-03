public class PrimeNumbersUpTo500 {
    public static void main(String[] args) {
        int limit = 500;
        System.out.println("Prime numbers from 0 to " + limit + ":");

        for (int i = 2; i <= limit; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }

    // Helper method to check if a number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        // Check divisors up to the square root of n for efficiency
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
