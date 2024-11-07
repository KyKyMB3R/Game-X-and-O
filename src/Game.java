import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class Game {
    static int randomNum;
    public static void main() throws IOException {
        Random rn = new Random();
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            System.out.println("Выберите с кем хотите играть: \n 1 - С компьютером \n 2 - С другом");
            System.out.println("Если хотите выключить то введите выкл");
            String inputVariable = reader.readLine();
            if (inputVariable.equalsIgnoreCase("Выкл")) {
                break;
            }
            else if (inputVariable.equals("1")) {
                randomNum = rn.nextInt(2) + 1;
                GameWithComputer.computer();
            }
            else if (inputVariable.equals("2")) {
                System.out.println("Введите имена игроков через пробел");
                String playersName = reader.readLine();
                Operational.players(playersName);
                System.out.println(" ");
                GameWithFriend.friend();
            }

        }
    }
}