//Day ->7
import java.util.*;
public class q8 {
    public static void main (String [] args) {
        Scanner sc=new Scanner (System.in);
        int m=sc.nextInt();
        int n=sc.nextInt();

        if (m>n) {
            System.out.println("0");

        } else {
            long sum=0;
            for (int i=m;i<=n;i++) {
                sum+=factorial(i);
            }
            System.out.println(sum);
        }
    }

    public static int factorial (int num){
        int fact=1;
        for (int i=1;i<=num;i++) {
            fact*=i;
        }
        return fact;
    }
}