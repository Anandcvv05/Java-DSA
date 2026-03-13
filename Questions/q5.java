//Day 4->1
import java.util.*;
public class q5{
    public static void main (String[]args){
        Scanner sc=new Scanner (System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();

        if (m>n) {
            System.out.println("1");

        } else {
            int product=1;
            for (int i=m;i<=n;i++) {
                product*=i;

            }
            System.out.println(product);
        }
    }
}