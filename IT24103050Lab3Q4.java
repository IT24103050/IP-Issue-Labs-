import java.util.Scanner;

public class IT24103050Lab3Q4 {
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);

        System.out.print("Enter a five digit number: ");
        String number = num.nextLine();  

        if (number.length() != 5) {
            System.out.println("Please enter exactly 5 digits.");
            return;
        }

        for (int i = 0; i < number.length(); i++) {
            System.out.print(number.charAt(i) + " ");
        }
    }
}