import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {
    public void guessTheNumber() {
        System.out.println("Вас приветствует игра \"Угадай число!\"" + System.lineSeparator() +
                "Введите число:") ;
        int value = new Random().nextInt(100);

        while (true) {
            int attempt = new Scanner(System.in).nextInt();

            if (attempt > value) {
                System.out.println("Заагаданнное число меньше!");
            }
            if (attempt < value) {
                System.out.println("Загаданное число больше!");
            }
            if (attempt == value) {
                System.out.println("Вы угадали!");
                break;
            }
        }
    }
}
