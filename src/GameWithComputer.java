import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class GameWithComputer {

    public static void computer() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Random rn = new Random();

        while (true) {
            // Проверка победы или ничьей
            Operational.checker();
            if (Operational.isWinner) { // Если есть победитель
                Operational.fieldShower();
                System.out.println("Сброс поля");
                break;
            }
            // Очередность хода зависит от того, кто ходит.
            // Если Game.randomNum == 1 или 3, то ходит компьютер, иначе — игрок.

            if (Game.randomNum == 1) { // Компьютер ходит за крестики (X)
                Operational.playerNumber = 2; // Компьютер ходит за крестики
                Operational.currentTurn();
                Operational.fieldShower();

                // Попытка выиграть (компьютер ищет, где он может победить)
                int move = Operational.canWin("X");
                if (move != -1) {
                    Operational.enter(String.valueOf(move + 1));  // Комп делает ход
                    Game.randomNum = 4;  // Следующий ход за игрока (нолики)
                    Operational.moveNumber++;
                    break;  // Прерываем текущую итерацию, чтобы переключить ход
                }

                // Блокировка победы противника
                Operational.blockOpponent();

                // Попытка заблокировать победу игрока, если он может победить
                move = Operational.canWin("O");
                if (move != -1) {
                    Operational.enter(String.valueOf(move + 1));
                    System.out.println("Компьютер заблокировал ход!");
                    Game.randomNum = 4;  // Следующий ход за игрока (нолики)
                    Operational.moveNumber++;
                    break;  // Прерываем текущую итерацию, чтобы переключить ход
                }

                // Если ни одна из стратегий не сработала, делаем случайный ход
                int randomMove = rn.nextInt(9) + 1;
                if (Operational.reEntry.contains(String.valueOf(randomMove))) {
                    continue;  // Если клетка уже занята, пробуем снова
                }

                System.out.println("Компьютер делает случайный ход!");
                Operational.enter(String.valueOf(randomMove));
                Operational.moveNumber++;
                Game.randomNum = 4;  // Следующий ход за игрока (нолики)
            }
            if (Game.randomNum == 2) {  // Игрок ходит за X
                System.out.printf("Игра с компьютером, ход номер: %d\n", Operational.moveNumber);
                Operational.fieldShower();
                Operational.playerNumber = 2;  // Игрок — 2 (крестики)
                Operational.currentTurn();
                System.out.println("Введите индекс клетки или выход для завершения игры");
                Operational.input = reader.readLine();

                try {
                    Integer.parseInt(Operational.input);
                } catch (NumberFormatException exception) {
                    System.out.println("Ошибка ввода");
                    continue;
                }

                int cell = Integer.parseInt(Operational.input);
                if (cell <= 0 || cell >= 10) {
                    System.out.println("Ошибка! Повторите ввод");
                    continue;
                }

                Operational.enter(Operational.input);
                Game.randomNum = 3;  // Следующий ход — нолики
                Operational.moveNumber++;
            }

            if (Game.randomNum == 3) { // Компьютер ходит за нолики (O)
                Operational.playerNumber = 1;  // Компьютер ходит за нолики
                Operational.currentTurn();
                Operational.fieldShower();

                // Попытка выиграть (компьютер ищет, где он может победить)
                int move = Operational.canWin("O");
                if (move != -1) {
                    Operational.enter(String.valueOf(move + 1));
                    Game.randomNum = 2;  // Следующий ход за игрока (крестики)
                    Operational.moveNumber++;
                    break;  // Прерываем текущую итерацию, чтобы переключить ход
                }

                // Блокировка победы противника
                Operational.blockOpponent();

                // Попытка заблокировать победу игрока, если он может победить
                move = Operational.canWin("X");
                if (move != -1) {
                    Operational.enter(String.valueOf(move + 1));
                    System.out.println("Компьютер заблокировал ход!");
                    Game.randomNum = 2;  // Следующий ход за игрока (крестики)
                    Operational.moveNumber++;
                    break;  // Прерываем текущую итерацию, чтобы переключить ход
                }

                // Если ни одна из стратегий не сработала, делаем случайный ход
                int randomMove = rn.nextInt(9) + 1;
                if (Operational.reEntry.contains(String.valueOf(randomMove))) {
                    continue;  // Если клетка уже занята, пробуем снова
                }

                System.out.println("Компьютер делает случайный ход!");
                Operational.enter(String.valueOf(randomMove));
                Game.randomNum = 2;
                Operational.moveNumber++;
                  // Следующий ход за игрока (крестики)
            }

            // Игрок делает ход за нолики
            if (Game.randomNum == 4) {  // Игрок ходит за O
                System.out.printf("Игра с компьютером, ход номер: %d\n", Operational.moveNumber);
                Operational.fieldShower();
                Operational.playerNumber = 1;  // Игрок — 1 (нолики)
                Operational.currentTurn();
                System.out.println("Введите индекс клетки или выход для завершения игры");
                Operational.input = reader.readLine();

                if (Operational.input.equalsIgnoreCase("выход")) {
                    break;  // Завершаем игру, если игрок ввел "выход"
                }

                try {
                    Integer.parseInt(Operational.input);
                } catch (NumberFormatException exception) {
                    System.out.println("Ошибка ввода");
                    continue;
                }

                int cell = Integer.parseInt(Operational.input);
                if (cell <= 0 || cell >= 10) {
                    System.out.println("Ошибка! Повторите ввод");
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
        }
    }
}

