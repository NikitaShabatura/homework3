import java.util.Scanner;

public class FactorialCalculator {
    public void factorialCalculator() {
        System.out.println("Введитте число для расчета факториала:");
        int value = new Scanner(System.in).nextInt();
        int result = 1;

        for (int i = 1; i <= value; i++) {
            result = result * i;
        }

        System.out.println(value + "! = " + result);
    }
}
