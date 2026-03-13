import java.util.*;
public class q12 {
    public static void main (String [] args) {
        Scanner sc= new Scanner (System.in) ;

        int m= sc.nextInt();
        int n=sc.nextInt();

        if (m>n) {
            System.out.println("Invalid Range");
            System.out.println("1");
            return;

        } else if (m==n && m % 2!=0) {
            System.out.println(m);
            return;
        }
        long product=1;
        boolean foundodd=false;

        for (int i=m;i<=n;i++) {
            if (i % 2!=0 && i % 5!=0) {
                product*=i;
                foundodd=true;

            } else if (product >100000) {
                System.out.println("product too large");
                return;
            }
        }
        if (! foundodd) {
            System.out.println("0");
        } else{
            System.out.println(product);
        }
    }
}