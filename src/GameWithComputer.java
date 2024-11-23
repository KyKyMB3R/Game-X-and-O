
import java.io.IOException;

public class GameWithComputer {
    static String indexMove;

    public static void playComputer() throws IOException {
        Operational.players("computer player");
        Operational.resetAll();
        while (true) {
            Operational.moveNumber++;
            Operational.controlOfTheRules();
            if (Operational.rulesEnforcer) {
                break;
            }
            Operational.fieldShower();
            System.out.println(Operational.moveNumber + ": ход");
            Operational.currentPlayer = Operational.orderOfTheMove(Operational.moveNumber);
            if (Operational.currentPlayer == 1) {
                switch (Operational.player1) {
                    case "computer":
                        System.out.println("Ходит комп за крестики");
                        indexMove = String.valueOf(Operational.computerMotion(1));
                        Operational.enter(indexMove);
                        break;
                    case "player":
                        System.out.println("Ходит игрок за крестики");
                        indexMove = String.valueOf(Operational.playerMotion(1));
                        Operational.appointRulesForStopGame(indexMove);
                        break;
                }
            } else if (Operational.currentPlayer == 0) {
                switch (Operational.player2) {
                    case "computer":
                        System.out.println("Ходит комп за нолики");
                        indexMove = String.valueOf(Operational.computerMotion(Operational.zero));
                        Operational.enter(indexMove);
                        break;
                    case "player":
                        System.out.println("Ходит игрок за нолики");
                        indexMove = String.valueOf(Operational.playerMotion(Operational.zero));
                        Operational.appointRulesForStopGame(indexMove);
                        break;
                }
            }
        }
    }
}
