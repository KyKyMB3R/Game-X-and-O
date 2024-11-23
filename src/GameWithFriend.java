import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class GameWithFriend {
    static String indexMove;

    public static void playFriends() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Введите имена игроков через пробел");
        Operational.players(reader.readLine());
        Operational.resetAll();
        while (true) {
            Operational.fieldShower();
            Operational.moveNumber++;
            Operational.controlOfTheRules();
            if (Operational.rulesEnforcer) {
                break;
            }
            System.out.println("ход # " + Operational.moveNumber);
            Operational.currentPlayer = Operational.orderOfTheMove(Operational.moveNumber);
            switch (Operational.currentPlayer) {
                case 1:
                    System.out.println("Ходит " + Operational.player1);
                    indexMove = String.valueOf(Operational.playerMotion(Operational.cross));
                    if (indexMove.equalsIgnoreCase(Operational.exit)) {
                        Operational.rulesEnforcer = true;
                        break;
                    }
                    Operational.enter(indexMove);
                    break;
                case 0:
                    System.out.println("Ходит " + Operational.player2);
                    indexMove = String.valueOf(Operational.playerMotion(Operational.zero));
                    if (indexMove.equalsIgnoreCase(Operational.exit)) {
                        Operational.rulesEnforcer = true;
                        break;
                    }
                    Operational.enter(indexMove);
                    break;
            }
        }
    }
}

