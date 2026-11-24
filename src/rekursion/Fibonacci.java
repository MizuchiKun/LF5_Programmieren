package rekursion;

import utils.UserInput;

import java.util.HashMap;

public class Fibonacci {
    private static final HashMap<Integer, Long> fibonacciCache = new HashMap<>();
    private static final HashMap<Integer, Long> fibonacciRecurCache = new HashMap<>();

    private static long fibonacci(int n) {
        return 0;
    }

    private static long fibonacciRecur(int n) {
        if (fibonacciRecurCache.containsKey(n)) {
            return fibonacciRecurCache.get(n);
        }

        if (n == 0)  return 0;
        if (n == 1)  return 1;

        long fib = fibonacciRecur(n-2) + fibonacciRecur(n-1);
        fibonacciRecurCache.put(n, fib);
        return fib;
    }

    public static void main() {
        int n = UserInput.readInt("Enter n to calculate nth Fibonacci number: ",
                                  i -> i > 0,
                                  "Number must be >0!\n");

        long fib = fibonacci(n);
        long fibRecur = fibonacciRecur(n);

        System.out.printf("Regular: %s\n", fib);
        System.out.printf("Recursive: %s\n\n", fibRecur);
    }
}
