package strukturiert.rekursion;

import utils.UserInput;

public class Ggt {
    private static int getGcd(int a, int b) {
        if (a <= b) {
            int temp = a;
            a = b;
            b = temp;
        }

        final int MAX_ITERATIONS = (int)1e6;
        for (int i = 0; i < MAX_ITERATIONS; i++) {
            int q = a / b;
            int r = a - (b*q);

            if(r == 0)  return b;

            a = b;
            b = r;
        }

        throw new IllegalArgumentException("Greatest common denominator could not be found.\n");
    }

    private static int recurseGcd(int a, int b) {
        // Source: https://en.wikipedia.org/wiki/Euclidean_algorithm.
        int q = a / b;
        int r = a - (b*q);

        if(r == 0)  return b;
        return recurseGcd(b, r);
    }

    private static int getGcdRec(int a, int b) {
        if (a <= b) {
            int temp = a;
            a = b;
            b = temp;
        }

        return recurseGcd(a, b);
    }

    public static void main() {
        System.out.println("Enter numbers to calculate the greatest common divisor of.");
        int a = UserInput.readInt("Enter number a: ",
                                  i -> i > 0,
                                  "Number must be >0!\n");
        int b = UserInput.readInt("Enter number b: ",
                                  i -> i > 0,
                                  "Number must be >0!\n");

        int gcdEuclid = getGcd(a, b);
        int gcdEuclidRec = getGcdRec(a, b);

        System.out.printf("Regular: %s\n", gcdEuclid);
        System.out.printf("Recursive: %s\n\n", gcdEuclidRec);
    }
}
