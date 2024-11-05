public class Check {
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
            String first = Table.field[combination[0]];
            String second = Table.field[combination[1]];
            String third = Table.field[combination[2]];

            if ((first.equals("X") || first.equals("O")) &&
                    first.equals(second) &&
                    second.equals(third)) {
                System.out.println("ПОБЕДА");

                return;
            }
        }
    }
}