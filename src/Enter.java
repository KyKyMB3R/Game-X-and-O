public class Enter {
    static String variable;
    public static String enter(String input){

        while (true) {

            switch (input) {
                case "1":
                    Table.field[0] = variable;
                    break;
                case "2":
                    Table.field[1] = variable;
                    break;
                case "3":
                    Table.field[2] = variable;
                    break;
                case "4":
                    Table.field[3] = variable;
                    break;
                case "5":
                    Table.field[4] = variable;
                    break;
                case "6":
                    Table.field[5] = variable;
                    break;
                case "7":
                    Table.field[6] = variable;
                    break;
                case "8":
                    Table.field[7] = variable;
                    break;
                case "9":
                    Table.field[8] = variable;
                    break;
            }
            return input;
        }
    }
}