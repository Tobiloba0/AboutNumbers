
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int userInput = input.nextInt();

        if (isEven(userInput)) System.out.println("Number is an even number.");
        if (isOdd(userInput)) System.out.println("Number is an odd number.");
        if (isPrimeNumber(userInput)) System.out.println("Number is a prime number.");
        if (isSquare(userInput)) System.out.println("Number is a square number.");
        if (isPerfectNumber(userInput)) System.out.println("Number is a perfect number.");
        if (isInteger(userInput)) System.out.println("Number is integer.");

    }

    public static boolean isEven(int number) {

        return number % 2 == 0;
    }

    public static boolean isOdd(int number) {
        return number % 2 != 0;
    }

    public static boolean isPrimeNumber(int number) {
        int factors = 0;

        for (int count = 1; count <= number; count++) {
            if (number % count == 0) {
                factors++;
            }
        }
        if (factors <= 2) {

            return true;
        }
        return false;
    }

    public static boolean isSquare(int number) {
        for (int counter = 1; counter < number; counter++) {
            if (counter * counter == number) {
                return true;
            }
        }
        return false;
    }

    public static boolean isPerfectNumber(int number) {
        int sum = 0;
        for (int count = 1; count < number; count++) {
            if (number % count == 0) {
                sum += count;
            }
        }
        return sum == number;
    }

    public static boolean isInteger(int number) {
        return (number + "").contains(".");
    }

    public static boolean wholeNumber(int number) {
        return isInteger(number);
    }

    public static boolean compositeNumber(double number) {
        int factors = 0;
        for (int index = 1; index <= number; index++) {
            if (number % index == 0) {
                factors++;
            }
        }
        return factors > 2;
    }

    public static boolean isAbundantNumber(int number) {
        int divisors = 0;

        for (int index = 1; index <= number; index++) {
            if (number % index == 0) {
                divisors += index;
            }
        }
        return divisors > number;
    }

    public static boolean deficientNumber(int number) {
        int divisors = 0;

        for (int index = 1; index <= number; index++) {
            if (number % index == 0) {
                divisors += index;
            }
        }
        return divisors < number;
    }

    public static boolean isCubeNumber(int number) {
        for (int counter = 1; counter * counter * counter <= number; counter++) {
            if (counter * counter * counter == number) {
                return true;
            }
        }
        return false;
    }

    public static boolean isPalindrome(int number) {
        int original = number;
        int reversed = 0;

        while (number > 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        return original == reversed;
    }

    public static int fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        int first = 0;
        int second = 1;

        for (int i = 2; i <= n; i++) {
            int next = first + second;
            first = second;
            second = next;
        }

        return second;
    }

    public static boolean isTriangular(int number) {
        int sum = 0;

        for (int i = 1; sum < number; i++) {
            sum += i;
            if (sum == number) {
                return true;
            }
        }

        return false;
    }
}
