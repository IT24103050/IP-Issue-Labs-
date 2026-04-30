import java.util.Scanner;

public class IT24103050Lab3Q3 {
    public static void main(String[] args) {
        Scanner rupee = new Scanner(System.in);

        System.out.print("Enter the amount: ");
        int amount = rupee.nextInt();

        int[] notes = {5000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int i = 0; i < notes.length; i++) {
            int count = amount / notes[i];
            amount = amount % notes[i];

            System.out.println(notes[i] + " Notes – " + count);
        }

    }
}