// Day 3->1
import java.util.*;
public class q4{
    public static void main(String [] args) {
        Scanner sc=new Scanner(System.in);
        int [] scores={45,78,12,89,34,67};

        int max = scores[0];
        int min = scores[0];

        for (int i=1;i<scores.length;i++) {
            if (scores [i]> max) {
                max=scores[i];
            }
            if (scores[i]<min) {
                min=scores[i];

            }
        }
        System.out.println("Max:" +max);
        System.out.println("Min:" +min);
    }
}
