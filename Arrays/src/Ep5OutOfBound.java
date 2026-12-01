public class Ep5OutOfBound {
    public static void main(String[] args) {
        int[] temps = {21, 24, 19, 26, 30, 28, 23};
        // lockers 0 to 6 exist, so locker 7 stops the program
        try {
            System.out.println(temps[7]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
