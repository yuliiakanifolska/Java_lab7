import java.util.Scanner;
import java.util.stream.IntStream;
import java.util.function.IntPredicate;

public class SuperPrime {

    private static final IntPredicate IS_PRIME = n -> {
        if (n < 2) return false;

        int limit = (int) Math.sqrt(n);
        return IntStream.rangeClosed(2, limit)
                .noneMatch(d -> n % d == 0);
    };

    private static int reverseDigits(int n) {
        int res = 0;
        while (n > 0) {
            int digit = n % 10;
            res = res * 10 + digit;
            n /= 10;
        }
        return res;
    }

    private static final IntPredicate IS_SUPER_PRIME = n ->
            IS_PRIME.test(n) && IS_PRIME.test(reverseDigits(n));

    private static long countSuperPrimes(int n) {
        return IntStream.rangeClosed(1, n)
                .filter(IS_SUPER_PRIME)
                .count();
    }

    private static void printSuperPrimes(int n) {
        IntStream.rangeClosed(1, n)
                .filter(IS_SUPER_PRIME)
                .forEach(x -> System.out.print(x + " "));
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Введіть n (1..1000, або 0 для виходу): ");
            int n = scanner.nextInt();

            if (n == 0) {
                System.out.println("Вихід з програми. Бувай!");
                break;
            }

            if (n < 1 || n > 1000) {
                System.out.println("Помилка: n має бути в діапазоні від 1 до 1000 (або 0 для виходу).");
                System.out.println();
                continue;
            }

            long count = countSuperPrimes(n);

            System.out.println("Кількість надпростих чисел до " + n + " = " + count);
            System.out.println("Надпрості числа:");
            printSuperPrimes(n);
            System.out.println("------------------------------------");
        }

        scanner.close();
    }
}
