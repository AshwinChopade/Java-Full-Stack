import java.util.Scanner;   //Scanner lives in java.util.Scanner
public class Ep1Main {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);  //System.in is a keyboard.The scanner object read what it type
        System.out.print("How many cups? ");
        int cups = keyboard.nextInt();   //the program wait here until number is typed
        System.out.println("Brewing " + cups + " cups.");
        keyboard.close();
    }
}