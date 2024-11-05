import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Table {
    static int muveNumber = 1;
    static int playerNumber;
    static String[] field = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9",};

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        while (true) {
            System.out.println("Ход номер: " + muveNumber);
            NumberOfPlayer.equatinPlayer();
            NumberOfPlayer.currentTurn();
            FieldShower.fieldShower();
            Check.checker();
            String input = reader.readLine();
            System.out.println("Введите выход чтобы завершить");
            if (input.equalsIgnoreCase("выход"))
                System.out.println("Введите индекс клетки");
            Enter.enter(input);
            muveNumber++;
        }
    }
}