import java.util.Random;

public class Operational {
    static int moveNumber = 1;
    static String input;
    static int playerNumber;
    static String winner = " ";
    static String[] field = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9",};
    static String variable;
    static String reEntry = " ";

    public static void equatingPlayer() {
        for (int i = 1; i <= moveNumber; i++) {
            playerNumber = i % 2 + 1;
        }
    }

    public static void currentTurn() {
        if (playerNumber == 1) {
            System.out.println("Ходят нолики");
            variable = "O";
        } else if (playerNumber == 2) {
            System.out.println("Ходят крестики");
            variable = "X";
        }
    }

    public static void checker() {
        // Все возможные выигрышные комбинации
        int[][] winningCombinations = {
                {0, 1, 2}, // строка 1
                {3, 4, 5}, // строка 2
                {6, 7, 8}, // строка 3
                {0, 3, 6}, // столбец 1
                {1, 4, 7}, // столбец 2
                {2, 5, 8}, // столбец 3
                {0, 4, 8}, // диагональ 1
                {2, 4, 6}  // диагональ 2
        };
        for (int[] combination : winningCombinations) {
            String first = field[combination[0]];
            String second = field[combination[1]];
            String third = field[combination[2]];

            if ((first.equals("O")) && first.equals(second) && second.equals(third)) {
                System.out.println("ПОБЕДА НОЛИКОВ");
                winner = "1";  // Победа
                System.out.println("ПОБЕДА НОЛИКОВ");
            }
            if (first.equals("X") && first.equals(second) && second.equals(third)) {
                winner = "1";  // Победа
                System.out.println("ПОБЕДА КРЕСТИКОВ");
            }
        }
    }


    public static void enter(String input) {
        if (reEntry.contains(input)) {
            return;
        }
        switch (input) {
            case "1":
                field[0] = variable;
                reEntry += input;
                break;
            case "2":
                field[1] = variable;
                reEntry += input;
                break;
            case "3":
                field[2] = variable;
                reEntry += input;
                break;
            case "4":
                field[3] = variable;
                reEntry += input;
                break;
            case "5":
                field[4] = variable;
                reEntry += input;
                break;
            case "6":
                field[5] = variable;
                reEntry += input;
                break;
            case "7":
                field[6] = variable;
                reEntry += input;
                break;
            case "8":
                field[7] = variable;
                reEntry += input;
                break;
            case "9":
                field[8] = variable;
                reEntry += input;
                break;
        }
    }

    public static void fieldShower() {
        System.out.println("      +");
        System.out.println("      |");
        System.out.println("     / \\");
        System.out.println("    /   \\");
        System.out.println("   /     \\");
        System.out.println("  /       \\");
        System.out.println(" /         \\");
        System.out.println("/---_---_---\\");
        System.out.print("| ");
        for (int i = 0; i < 3; i++) {
            System.out.print(field[i] + " | ");
        }
        System.out.println("\n|---|---|---|");
        System.out.print("| ");
        for (int i = 3; i < 6; i++) {
            System.out.print(field[i] + " | ");
        }
        System.out.println("\n|---|---|---|");
        System.out.print("| ");
        for (int i = 6; i < 9; i++) {
            System.out.print(field[i] + " | ");
        }

        System.out.println("\n\\---|---|---/");
    }

    public static void players(String playerName) {
        Random rn = new Random();
        String[] playerNameSplit = playerName.split(" ");
        int randomNum = rn.nextInt(2) + 1;
        System.out.println("Игрок " + playerNameSplit[randomNum - 1] + " играет за крестики");
    }
}

