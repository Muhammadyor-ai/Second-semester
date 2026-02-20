public class MathTool {
    public static long factorialRecursive(long n) {
        if (n == 0 || n == 1) return 1;
        else return n * factorialRecursive(n - 1);
    }
    public static long factorialInterative(long n) {
        long result = 1;
        for (long i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

}
