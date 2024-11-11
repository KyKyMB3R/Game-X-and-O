import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class GameWithFriend {
    public static void friend() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            if (Game.randomNum == 1)       {                                              // player1
                System.out.println("Игра с другом \n" + "Ход номер: " + Operational.moveNumber +
                        "\nХодит: " + Operational.player1);
            Operational.equatingPlayer();
            Operational.currentTurn();
            Operational.fieldShower();
            System.out.println("Введите индекс клетки");
            System.out.println("Введите выход чтобы завершить");
            Operational.checker();
            if (Operational.isWinner) { // Победа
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
            if (Operational.reEntry.contains(Operational.input)) {
            System.out.println("Ошибка ввода, поле уже занято, повторите");
            continue;
            }
            Operational.enter(Operational.input);
            Operational.moveNumber++;
                Game.randomNum += 1;
        }
            if (Game.randomNum == 2)                                                                   //player2
                System.out.println("Игра с другом \n" + "Ход номер: " + Operational.moveNumber +
                        "\nХодит:  " + Operational.player2);
            Operational.equatingPlayer();
            Operational.currentTurn();
            Operational.fieldShower();
            System.out.println("Введите индекс клетки");
            System.out.println("Введите выход чтобы завершить");
            Operational.checker();
            if (Operational.isWinner) { // Победа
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
            if (Operational.reEntry.contains(Operational.input)) {
                System.out.println("Ошибка ввода, поле уже занято, повторите");
                continue;
            }
            Operational.enter(Operational.input);
            Operational.moveNumber++;
            Game.randomNum -= 1;
        }
        }

    }

