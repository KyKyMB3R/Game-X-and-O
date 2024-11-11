import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class GameWithComputer {
    static int randomMove;
    static  boolean a = true;

    public static void computer() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Random rn = new Random();

        while (true) {

            Operational.checker();
            if (Operational.isWinner) {
                Operational.fieldShower();
                System.out.println("Сброс поля");
                break;
            }
            if (Game.randomNum == 1) { while (true) {

                Operational.playerNumber = 2;
                Operational.currentTurn();
                Operational.fieldShower();
                int move = Operational.canWin("X");
                if (move != -1) {
                    Operational.enter(String.valueOf(move + 1));
                    Game.randomNum = 4;
                    Operational.moveNumber++;
                    Operational.fieldShower();
                    a = false;
                    continue;
                }
                Operational.blockOpponent();
                move = Operational.canWin("O");
                if (move != -1) {
                    Operational.enter(String.valueOf(move + 1));
                    System.out.println("Компьютер заблокировал ход!");
                    a = false;
                    Game.randomNum = 4;
                    Operational.moveNumber++;
                    Operational.fieldShower();
                    break;
                }
                if (Operational.reEntry.contains(String.valueOf(randomMove))) {
                    if (Operational.reRepeatMove.equalsIgnoreCase(Operational.variable)) {
                        if (Game.randomNum == 1) {
                            Game.randomNum = 4;
                            break;
                        }
                        return ;
                    }
                }
                if (a) {
                        randomMove = rn.nextInt(9) + 1;
                        System.out.println("Компьютер делает случайный ход!");
                        Operational.enter(String.valueOf(randomMove));
                        Operational.moveNumber++;
                        Game.randomNum = 4;
                        Operational.fieldShower();
                        break;
                    }
                }
            } else if (Game.randomNum == 2) {
                System.out.printf("Игра с компьютером, ход номер: %d\n", Operational.moveNumber);
                Operational.fieldShower();
                Operational.playerNumber = 2;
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
                    Operational.fieldShower();
                    continue;
                }

                int cell = Integer.parseInt(Operational.input);
                if (cell <= 0 || cell >= 10) {
                    System.out.println("Ошибка! Повторите ввод");
                    continue;
                }
                Operational.enter(Operational.input);
                Game.randomNum = 3;  // Следующий ход — крестики
                Operational.moveNumber++;
                Operational.fieldShower();
            } else if (Game.randomNum == 3) {
                while (true) {
                    Operational.playerNumber = 1;
                    Operational.currentTurn();

                    Operational.fieldShower();
                    int move = Operational.canWin("O");
                    if (move != -1) {
                        Operational.enter(String.valueOf(move + 1));
                        Game.randomNum = 2;
                        Operational.moveNumber++;
                        Operational.fieldShower();
                        continue;
                    }
                    Operational.blockOpponent();
                    move = Operational.canWin("X");
                    if (move != -1) {
                        Operational.enter(String.valueOf(move + 1));
                        System.out.println("Компьютер заблокировал ход!");
                        Game.randomNum = 2;
                        Operational.moveNumber++;
                        Operational.fieldShower();
                        return;

                    } else if (Operational.reEntry.contains(String.valueOf(randomMove))) {
                        return;
                    } else {
                        randomMove = rn.nextInt(9) + 1;
                        System.out.println("Компьютер делает случайный ход!");
                        Operational.enter(String.valueOf(randomMove));
                        Operational.moveNumber++;
                        Game.randomNum = 2;
                        Operational.fieldShower();
                        break;
                    }
                }
            }
            // Следующий ход за игрока (нолики)
            if (Game.randomNum == 4) {
                System.out.printf("Игра с компьютером, ход номер: %d\n", Operational.moveNumber);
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
                    Operational.fieldShower();
                    continue;
                }

                int cell = Integer.parseInt(Operational.input);
                if (cell <= 0 || cell >= 10) {
                    System.out.println("Ошибка! Повторите ввод");
                    Operational.fieldShower();
                    continue;
                }
                Operational.enter(Operational.input);
                Game.randomNum = 1;  // Следующий ход — крестики
                Operational.moveNumber++;
            }
            if (Operational.moveNumber == 9) { // Если поле заполнилось (ничья)
                Operational.fieldShower();
                System.out.println("Ничья, сброс поля");
                break;
            }
            if (Operational.isWinner) { // Если есть победитель
                Operational.fieldShower();
                System.out.println("Сброс поля");
                break;
            }
        }
    }
}






