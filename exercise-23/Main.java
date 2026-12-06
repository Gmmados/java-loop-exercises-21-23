import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String correctPassword = "Java123";
        String password = "";

        while (!password.equals(correctPassword)) {
            System.out.print("Enter the password: ");
            password = input.nextLine();

            if (!password.equals(correctPassword)) {
                System.out.println("Incorrect password. Try again.");
            }
        }

        System.out.println("Password accepted.");
        input.close();
    }
}
