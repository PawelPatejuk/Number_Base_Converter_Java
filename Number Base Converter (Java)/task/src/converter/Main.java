package converter;

import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);

    public static BigInteger convertToDecimal(String num, int sourceBase) {
        StringBuilder numReversed = new StringBuilder(num).reverse();

        BigInteger result = BigInteger.ZERO;
        for (int i = 0; i < num.length(); i++) {
            char c = numReversed.charAt(i);
            int curr = 0;

            if (c >= '0' && c <= '9') curr = c - '0';
            else if (c >= 'a' && c <= 'z') curr = c - 'a' + 10;

            result = result.add(BigInteger.valueOf((long) (curr * Math.pow(sourceBase, i))));
        }

        return result;
    }

    public static String convertToTargetBase(BigInteger numDecimal, int targetBase) {
        if (numDecimal.equals(BigInteger.ZERO)) return "0";

        StringBuilder result = new StringBuilder();
        while (numDecimal.signum() == 1) {
            int remainder = numDecimal.mod(BigInteger.valueOf(targetBase)).intValue();
            char c;

            if (remainder < 10) c = (char) ('0' + remainder);
            else c = (char) ('a' + (remainder - 10));

            result.append(c);
            numDecimal = numDecimal.divide(BigInteger.valueOf(targetBase));
        }
        return result.reverse().toString();
    }

    public static String convert(String numSourceBase, int sourceBase, int targetBase) {
        BigInteger numDecimal = convertToDecimal(numSourceBase, sourceBase);

        return convertToTargetBase(numDecimal, targetBase);
    }

    public static BigInteger convertToDecimalF(String num, int sourceBase) {
        StringBuilder numReversed = new StringBuilder(num);

        BigInteger result = BigInteger.ZERO;
        for (int i = 0; i < num.length(); i++) {
            char c = numReversed.charAt(i);
            int curr = 0;

            if (c >= '0' && c <= '9') curr = c - '0';
            else if (c >= 'a' && c <= 'z') curr = c - 'a' + 10;

            result = result.add(BigInteger.valueOf((long) (curr * Math.pow(sourceBase, -i))));
        }

        return result;
    }

    public static String convertToTargetBaseF(BigInteger numDecimal, int targetBase) {
        if (numDecimal.equals(BigInteger.ZERO)) return "0";

        StringBuilder result = new StringBuilder();
        while (numDecimal.signum() == 1) {
            int remainder = numDecimal.mod(BigInteger.valueOf(targetBase)).intValue();
            char c;

            if (remainder < 10) c = (char) ('0' + remainder);
            else c = (char) ('a' + (remainder - 10));

            result.append(c);
            numDecimal = numDecimal.divide(BigInteger.valueOf(targetBase));
        }
        return result.reverse().toString();
    }

    public static String convertF(String numSourceBase, int sourceBase, int targetBase) {
        BigInteger numDecimal = convertToDecimalF(numSourceBase, sourceBase);

        return convertToTargetBaseF(numDecimal, targetBase);
    }

    public static void main(String[] args) {

        for (;;) {
            System.out.print("Enter two numbers in format: {source base} {target base} (To quit type /exit) ");
            String[] numbers = scanner.nextLine().split(" ");

            if (numbers[0].equals("/exit")) return;

            int sourceBase = Integer.parseInt(numbers[0]);
            int targetBase = Integer.parseInt(numbers[1]);

            for (;;) {
                System.out.println("Enter number in base " + sourceBase + " to convert to base " + targetBase + " (To go back type /back)");
                String num = scanner.nextLine();
                if (num.equals("/back")) break;

                String[] wholeNumber = num.split("\\.");

                System.out.println("Conversion result: " + convert(wholeNumber[0], sourceBase, targetBase) + "." + convertF(wholeNumber[1], sourceBase, targetBase));
            }
        }
    }
}
