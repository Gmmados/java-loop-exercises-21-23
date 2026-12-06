import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        while (number <= 0) {
            System.out.print("Please enter a positive number: ");
            number = input.nextInt();
        }

        while (number >= 0) {
            System.out.print(number);
            if (number > 0) {
                System.out.print(" ");
            }
            number--;
        }

        input.close();
    }
}
