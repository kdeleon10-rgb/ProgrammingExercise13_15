
import java.math.BigInteger;
import java.util.Scanner;

public class Exercise13_15 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the first rational number (a/b): ");
        String first = input.next();

        System.out.print("Enter the second rational number (a/b): ");
        String second = input.next();

        String[] firstParts = first.split("/");
        String[] secondParts = second.split("/");

        Rational r1 = new Rational(
                new BigInteger(firstParts[0]),
                new BigInteger(firstParts[1])
        );

        Rational r2 = new Rational(
                new BigInteger(secondParts[0]),
                new BigInteger(secondParts[1])
        );

        System.out.println(r1 + " + " + r2 + " = " + r1.add(r2));
        System.out.println(r1 + " - " + r2 + " = " + r1.subtract(r2));
        System.out.println(r1 + " * " + r2 + " = " + r1.multiply(r2));
        System.out.println(r1 + " / " + r2 + " = " + r1.divide(r2));

        input.close();
    }
}
