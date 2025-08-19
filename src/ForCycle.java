import java.util.Scanner;

public class ForCycle {
    public void forCycle() {
        int value = new Scanner(System.in).nextInt();

        for (int i = 0; i <= value; i++) {
            for (int y = 0; y <= value; y++) {
                if (i * y == value) {
                    System.out.println(i + " * " + y);
                }
            }
        }
    }
}
