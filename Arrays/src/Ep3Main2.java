public class Ep3Main2 {
    public static void main(String[] args){
        int[] temps = {21, 24, 19, 26, 30, 28, 23};

        // classic for: we need the locker number
        // classic for gives index
        for (int i = 0; i < temps.length; i++) {
            System.out.println("Day " + i + ": " + temps[i]);
        }

        // for-each: we only need every value once
        //for- each gives every value. no counter, no index
        int total = 0;
        for (int t : temps) {
            total += t;
        }
        System.out.println("Total: " + total);
        System.out.println("Average: " + total / (double) temps.length);  //cast to double for decimal
    }
}
