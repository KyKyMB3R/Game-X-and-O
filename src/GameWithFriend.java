import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class GameWithFriend {

    static String indexMove;
    static int player0;

    public static void friend() throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Введите имена игроков через пробел");
        Operational.players(reader.readLine());
        while (true) {
            Operational.checker();
            if (Operational.isWinner) {
                Operational.fieldShower();
                System.out.println("Сброс поля");
                Operational.field = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9"};
                Operational.moveNumber = 0;
                break;
            }
            Operational.fieldShower();
            Operational.moveNumber++;
            if (Operational.moveNumber == 10) {
                Operational.field = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9"};
                System.out.println("Ничья, сброс поля");
                break;
            }
            System.out.println("ход # " + Operational.moveNumber);
            player0 = Operational.orderOfTheMove(Operational.moveNumber);
                switch (player0) {
                    case 1:
                        System.out.println("Ходит " + Operational.player1);
                        indexMove = String.valueOf(Operational.playerMotion(1));
                        Operational.enter(indexMove);
                        break;
                    case 0:
                        System.out.println("Ходит " + Operational.player2);
                        indexMove = String.valueOf(Operational.playerMotion(2));
                        Operational.enter(indexMove);
                        break;
                }
        }
    }
}

