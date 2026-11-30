package strukturiert.rekursion;

import utils.UserInput;

public class Fakultaet {
    private static long factorialIter(int n) {
        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }

    private static long factorialRecursive(int n) {
        // (I don't see the point of using recursion for this, or most cases.)
        if (n == 1)  return n;
        return n * factorialRecursive(n-1);
    }

    public static void main() {
        final int n = UserInput.readInt("Enter n of n!: ",
                                        i -> i > 0,
                                        "n must be >0!\n");
        long factIter = factorialIter(n);
        long factRecur = factorialRecursive(n);

        System.out.printf("Iteratively: %d\n", factIter);
        System.out.printf("Recursively: %d\n", factRecur);
    }
}
