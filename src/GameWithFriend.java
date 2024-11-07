import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class GameWithFriend {
    public static void friend() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            System.out.println("Игра с другом \n" + "Ход номер: " + Operational.moveNumber);
            Operational.equatingPlayer();
            Operational.currentTurn();
            Operational.fieldShower();
            System.out.println("Введите индекс клетки");
            System.out.println("Введите выход чтобы завершить");
            Operational.checker();
            if (Operational.winner.equalsIgnoreCase("1"))  { // Победа
                System.out.println("Сброс поля");
                break;
            }
            Operational.input = reader.readLine();
            if (Operational.input.equalsIgnoreCase("выход")) {
                break;
            }
            try {
                Integer.parseInt(Operational.input);
            } catch (NumberFormatException exception) {
                System.out.println("Ошибка ввода");
                continue;
            }
            if (Integer.parseInt(Operational.input) <= 0) {
                System.out.println("Ошибка повторите");
                continue;
            }
            if (Integer.parseInt(Operational.input) >= 10) {
                System.out.println("Ошибка повторите");
                continue;
            }
            Operational.enter(Operational.input);
            Operational.moveNumber++;
        }
    }
}
