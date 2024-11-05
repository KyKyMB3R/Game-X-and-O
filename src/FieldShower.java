public class FieldShower {
    public static void fieldShower() {
        for (int i = 0; i < 3; i++) {
            System.out.print(Table.field[i] + " ");
        }
        System.out.println("");
        for (int i = 3; i < 6; i++) {
            System.out.print(Table.field[i] + " ");
        }
        System.out.println("");
        for (int i = 6; i < 9; i++) {
            System.out.print(Table.field[i] + " ");
        }
        System.out.println("");
    }
}
