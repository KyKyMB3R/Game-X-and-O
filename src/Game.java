import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class Game {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            System.out.println("Выберите с кем хотите играть: \n 1 - С компьютером \n 2 - С другом");
            System.out.println("Если хотите выключить то введите выкл");
            String inputVariable = reader.readLine();
            if (inputVariable.equals("2")) {
                System.out.println("Введите имена игроков через пробел");
                String playersName = reader.readLine();
                Operational.players(playersName);

                System.out.println("");
                GameWithFriend.friend();
            }
            if (inputVariable.equals("1")) {
                System.out.println("Введите ваше имя");
                String playersName = reader.readLine() + " Комп";
                Operational.players(playersName);
                GameWithComputer.computer();
            }
            if (inputVariable.equalsIgnoreCase("Выкл")) {
                break;
            }
        }
    }
}