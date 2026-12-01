import java.util.Arrays;
public class Ep6TwoDimArray {
    public static void main(String[] args) {
        // 3 rows of 4 seats, 0 = free
        int[][] seats = new int[3][4];
        seats[1][2] = 1; // Priya books row 1, seat 2

        System.out.println("Rows: " + seats.length + ", seats per row: " + seats[0].length);
        for (int[] row : seats) {
            System.out.println(Arrays.toString(row));
        }
    }
}
