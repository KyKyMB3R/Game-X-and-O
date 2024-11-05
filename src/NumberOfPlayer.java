class NumberOfPlayer {

    public static void equatinPlayer() {
        for (int i = 1; i <= Table.muveNumber; i++) {
            Table.playerNumber = i % 2 + 1;
        }
    }
    public static String currentTurn(){
        if (Table.playerNumber == 1) {
            System.out.println("Ходят нолики");
            Enter.variable = "O";
        } else {
            System.out.println("Ходят крестики");
            Enter.variable = "X";
        } return Enter.variable;
    }
}