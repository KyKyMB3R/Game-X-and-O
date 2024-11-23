
import java.io.IOException;

public class GameWithComputer {
    static String indexMove;
    static int player0;

    public static void computer() throws IOException {
        Operational.players("computer player");
        Operational.moveNumber = 0;
        Operational.isWinner = false;
        Operational.reEntry = "";
        Operational.switcher = false;
        Operational.field = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9"};
        while (true) {
            if (Operational.switcher) {
                break;
            }
            Operational.checker();
            if (Operational.isWinner) {
                Operational.fieldShower();
                System.out.println("Сброс поля");
                break;
            }
            Operational.fieldShower();
            Operational.moveNumber++;
            if (Operational.moveNumber == 10) {
                Operational.field = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9"};
                System.out.println("Ничья, сброс поля");
                break;
            }
            System.out.println(Operational.moveNumber + ": ход");
            player0 = Operational.orderOfTheMove(Operational.moveNumber);
            if (player0 == 1) {
                switch (Operational.player1) {
                    case "computer":
                        System.out.println("Ходит комп за крестики");
                        indexMove = String.valueOf(Operational.computerMotion(1));
                        Operational.enter(indexMove);
                        break;
                    case "player":
                        System.out.println("Ходит игрок за крестики");
                        indexMove = String.valueOf(Operational.playerMotion(1));
                        if (indexMove.equalsIgnoreCase("-1")) {
                            Operational.switcher = true;
                            break;
                        }
                        Operational.enter(indexMove);
                        break;
                }
            } else if (player0 == 0) {
                switch (Operational.player2) {
                    case "computer":
                        System.out.println("Ходит комп за нолики");
                        indexMove = String.valueOf(Operational.computerMotion(2));
                        Operational.enter(indexMove);
                        break;
                    case "player":
                        System.out.println("Ходит игрок за нолики");
                        indexMove = String.valueOf(Operational.playerMotion(2));
                        if (indexMove.equalsIgnoreCase("-1")) {
                            Operational.switcher = true;
                            break;
                        }
                        Operational.enter(indexMove);
                        break;
                }
            }
        }
    }
}
