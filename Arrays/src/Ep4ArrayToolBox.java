import java.util.Arrays;  //one import unlock toolbox
public class Ep4ArrayToolBox {
    public static void main(String[] args) {
        int[] temps = {21, 24, 19, 26, 30, 28, 23};
        System.out.println(Arrays.toString(temps));   //print whole rows, printing only temp gives address

        Arrays.sort(temps);  //Sort in place, the original order is gone
        System.out.println(Arrays.toString(temps));

        int[] scores = new int[5];
        Arrays.fill(scores, 10);  //every slot get same values, all 5 gets 10
        System.out.println(Arrays.toString(scores));
    }
}
