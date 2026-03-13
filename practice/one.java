import java.util.*;
public class one {
    public static void main (String [] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter a number");
        int num=sc.nextInt();

        System.out.println(num);

        for (int i=1;i<11;i++) {
            System.out.println(num+"*"+i+"="+(num*i));

        }
        sc.close();
    }
}