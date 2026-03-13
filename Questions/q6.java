// // Day 5->1
import java.util.*;
public class q6{
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);

        int m=sc.nextInt();
        int n=sc.nextInt();

        if (m>n) {
            System.out.println("1");

        } else {
            int product=1;
            for (int i=m;i<=n;i++){
                if(i% 2 !=0){
                    product*=i;
                }
            }
            System.out.println(product);
        }
    }
}
