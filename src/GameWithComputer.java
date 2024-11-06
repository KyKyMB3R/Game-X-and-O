import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class GameWithComputer {

    public static void computer() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        Random rn = new Random();
        while (true) {
            System.out.println("Игра с компьютером \n" + "Ход номер: " + Operational.moveNumber);
            Operational.fieldShower();
            Operational.checker();
            if (Operational.winner.equalsIgnoreCase("1")) { // Победа
                System.out.println("Сброс поля");
                break;
            }
            if (Game.randomNum == 1) {         // комп ходит за крестики
                System.out.println("Вы ходите за крестики");
                Operational.playerNumber = 2;
                Operational.currentTurn();
                int randomNum = rn.nextInt(9) + 1;
                System.out.println("Компьютер играет" );
                Operational.enter(String.valueOf(randomNum));
                Game.randomNum = 2;
                Operational.moveNumber++;
            }
            else if (Game.randomNum == 4) {         // комп ходит за нолики
                Operational.playerNumber = 1;
                Operational.currentTurn();
                int randomNum = rn.nextInt(9) + 1;
                System.out.println("Компьютер играет" );
                Operational.enter(String.valueOf(randomNum));
                Game.randomNum = 2;
                Operational.moveNumber++;
            }
            else if (Game.randomNum == 2) {            // я хожу за нолики
                Operational.playerNumber = 1;
                Operational.currentTurn();
                Operational.input = reader.readLine();
                if (Operational.input.equalsIgnoreCase("выход")) {
                    break;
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
            }
            else if (Game.randomNum == 3) {            // я хожу за крестики
                Operational.playerNumber = 2;
                Operational.currentTurn();
                Operational.input = reader.readLine();
                if (Operational.input.equalsIgnoreCase("выход")) {
                    break;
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
                Game.randomNum = 4;
                Operational.moveNumber++;
            }
        }
    }
}

