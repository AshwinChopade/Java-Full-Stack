import java.util.Scanner;

public class Ep2Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        // print, not println: the cursor waits on the same line as the question.
        System.out.print("Your full name: ");
        // nextLine() reads everything up to Enter, spaces included.
        String name = keyboard.nextLine();
        System.out.println("Welcome, " + name + "!");
        keyboard.close();
    }
}
