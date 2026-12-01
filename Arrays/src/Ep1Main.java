//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Ep1Main {
    public static void main(String[] args) {
        //one linr builds seven lockers, all holding int
        int[] temp= new int[7];
        System.out.println("Lockers: "+ temp.length);
        System.out.println("Locker 0 starts as "+ temp[0]);
        temp[0]= 21;
        System.out.println("Locker 0 holds "+temp[0]);

        //every type has its own starting value
        double[] prices= new double[2];
        boolean[] present= new boolean[2];
        String[] guests = new String[4];
        System.out.println(prices[0]+" "+ present[0]+" "+guests[0]);
    }
}