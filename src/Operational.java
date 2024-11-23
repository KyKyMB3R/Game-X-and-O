import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class Operational {
    static int randomMove;
    static int moveNumber = 0;
    static int playerNumber = 0;
    static String[] field = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9"};
    static String variable;
    static String reEntry = "";
    static String player1 = "";
    static String player2 = "";
    static boolean isWinner = false;
    static int playerMove;
    static int playerIndex;
    static int computerIndex;
    static String[] playerNameSplit;
    static String input;
    static boolean switcher = false;

    public static void checker() {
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
                isWinner = true;  // Победа
            }
            if (first.equals("X") && first.equals(second) && second.equals(third)) {
                isWinner = true;  // Победа
                System.out.println("ПОБЕДА КРЕСТИКОВ");
            }
        }

        boolean fullBoard = true;
        for (String cell : field) {
            if (cell.equals("1") || cell.equals("2") || cell.equals("3") || cell.equals("4") ||
                    cell.equals("5") || cell.equals("6") || cell.equals("7") || cell.equals("8") ||
                    cell.equals("9")) {
                fullBoard = false;
                break;
            }
        }
        if (fullBoard) {
            System.out.println("Ничья!");
            isWinner = true;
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
        try {
            playerName.split(" ");
        } catch (Exception exception) {
            System.out.println("Ошибка ввода имен");
            return;
        }
        playerNameSplit = playerName.split(" ");
        int randomNum = rn.nextInt(2) + 1;
        int indexPl1 = randomNum - 1;
        player1 = playerNameSplit[indexPl1];
        System.out.println(player1 + " Игрок 1");
        player2 = playerNameSplit[indexPl1 == 0 ? 1 : 0];
        System.out.println(player2 + " Игрок 2");
    }

    // Функция для блокировки хода противника
    public static int blockOpponent(String variableOpponent) {
        return canWin(variableOpponent);
    }

    // Функция для проверки возможного победного хода
    public static int canWin(String playerSymbol) {
        int[][] winningCombinations = {
                {0, 1, 2}, {3, 4, 5}, {6, 7, 8},
                {0, 3, 6}, {1, 4, 7}, {2, 5, 8},
                {0, 4, 8}, {2, 4, 6}
        };

        // Перебираем все возможные комбинации и ищем возможность для победы
        for (int[] combination : winningCombinations) {
            int countPlayer = 0;
            int emptyCell = -1;
            for (int i = 0; i < 3; i++) {
                if (field[combination[i]].equals(playerSymbol)) {
                    countPlayer++;
                } else if (field[combination[i]].equals(String.valueOf(combination[i] + 1))) {
                    emptyCell = combination[i];
                }
            }

            // Если найдено два символа игрока и одно пустое место, то можно победить
            if (countPlayer == 2 && emptyCell != -1) {
                return emptyCell;  // Возвращаем индекс пустой клетки для победы
            }
        }

        return -1; // Нет выигрышного хода
    }

    public static int orderOfTheMove(int moveNumber) {
        for (int i = 1; i <= moveNumber; i++) {
            playerMove = i % 2;
        }
        return playerMove;
    }

    public static int computerMotion(int x) {
        Random rn = new Random();

        playerNumber = x;
        variable = (playerNumber == 1) ? "X" : "O";

        String variableOpponent = (variable.equals("X")) ? "O" : "X";
        if (canWin(variable) != -1) {
            computerIndex = canWin(variable) + 1;
        } else if (blockOpponent(variableOpponent) != -1) {
            System.out.println("Компьютер блокирует победу противника!");
            computerIndex = blockOpponent(variableOpponent) + 1;
        } else {
            while (true) {
                randomMove = rn.nextInt(9) + 1;
                if (reEntry.contains(String.valueOf(randomMove))) {
                    continue;
                } else {
                    computerIndex = randomMove;
                    break;
                }
            }
        }
        return computerIndex;
    }

    public static int playerMotion(int x) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        playerNumber = x;
        variable = (playerNumber == 1) ? "X" : "O";
        while (true) {
            input = reader.readLine();
            if (input.equalsIgnoreCase("выход")) {
                System.out.println("Выход");
                playerIndex = -1;
                return playerIndex;
            }
            try {
                Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Ошибка ввода");
                continue;
            }
            if (Integer.parseInt(input) <= 0) {
                System.out.println("Ошибка повторите");
                continue;
            }
            if (Integer.parseInt(input) >= 10) {
                System.out.println("Ошибка повторите");
                continue;
            }
            if (reEntry.contains(input)) {
                System.out.println("Ошибка ввода, поле уже занято, повторите");
                continue;
            }
            return playerIndex = Integer.parseInt(input);
        }
    }
    static void resetComputer() {
        moveNumber = 0;
        isWinner = false;
        reEntry = "";
        switcher = false;
        field = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9"};

    }
    static void resetFriends() {

        moveNumber = 0;
        isWinner = false;
        reEntry = "";
        switcher = false;
        field = new String[]{"1", "2", "3", "4", "5", "6", "7", "8", "9"};
    }
}