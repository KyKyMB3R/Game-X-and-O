import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class GameWithComputer {

    public static void computer() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Random rn = new Random();
        while (true) {
            if (Operational.winner.equalsIgnoreCase("1")) { // Победа
                Operational.fieldShower();
                System.out.println("Сброс поля");
                break;
            }
            if (Operational.moveNumber == 10) {
                System.out.println("Ничья, сброс поля");
                Operational.fieldShower();
                break;
            }
            Operational.checker();

            if (Game.randomNum == 1) {         // комп ходит за крестики
                Operational.playerNumber = 2;
                int randomNum = rn.nextInt(9) + 1;
                if (Operational.reEntry.contains(String.valueOf(randomNum))) {
                    System.out.print(" ");
                } else {
                    System.out.println(STR."Игра с компьютером ход номер: \{Operational.moveNumber}");
                    Operational.fieldShower();
                    Operational.currentTurn();
                    System.out.println("Компьютер сделал свой ход!");
                    Operational.enter(String.valueOf(randomNum));
                    Game.randomNum = 4;
                    Operational.moveNumber++;
                    Operational.fieldShower();
                }
            } else if (Game.randomNum == 3) {         // комп ходит за нолики
                Operational.playerNumber = 1;
                int randomNum = rn.nextInt(9) + 1;
                if (Operational.reEntry.contains(String.valueOf(randomNum))) {
                    continue;
                } else {
                    System.out.println(STR."Игра с компьютером ход номер: \{Operational.moveNumber}");
                    Operational.fieldShower();
                    Operational.currentTurn();
                    System.out.println("Компьютер сделал свой ход!");
                    Operational.enter(String.valueOf(randomNum));
                    Game.randomNum = 2;
                    Operational.moveNumber++;

                }
            } else if (Game.randomNum == 4) {            // я хожу за нолики
                System.out.println(STR."Игра с компьютером ход номер: \{Operational.moveNumber}");
                Operational.fieldShower();
                Operational.playerNumber = 1;
                Operational.currentTurn();
                System.out.println("Введите индекс клетки или выход для завершения игры");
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
                Game.randomNum = 1;
                Operational.moveNumber++;
            } else if (Game.randomNum == 2) {            // я хожу за крестики
                System.out.println(STR."Игра с компьютером ход номер: \{Operational.moveNumber}");
                Operational.fieldShower();
                Operational.playerNumber = 2;
                Operational.currentTurn();
                System.out.println("Введите индекс клетки или выход для завершения игры");
                Operational.input = reader.readLine();
                if (Operational.input.equalsIgnoreCase("выход")) {
                    System.out.println("Выход из игры");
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
                Game.randomNum = 3;
                Operational.moveNumber++;
            }
        }
    }
}

