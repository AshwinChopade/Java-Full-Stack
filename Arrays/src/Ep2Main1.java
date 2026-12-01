public class Ep2Main1 {
    public static void main(String[] args){

        // the values are known, so Java counts the lockers for us
        int[] temps = {21, 24, 19, 26, 30, 28, 23};  //Braces build and fill in one step Java counts the value for the size
        System.out.println("Length: " + temps.length);
        System.out.println("First: " + temps[0]);
        System.out.println("Last: " + temps[temps.length - 1]);

        int wed = temps[2];
        temps[2] = 17;  //store and replaces what was there. the old 19 is gone but wed kept the copy of 19
        System.out.println("Wednesday: " + wed + " then " + temps[2]);

    }
}
