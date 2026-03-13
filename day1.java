import java.util.*;
public class day1 {
    public static void main (String [] args) {
        Scanner sc=new Scanner (System.in);
        int batchSize=sc.nextInt();

        if (batchSize>0 && (batchSize & (batchSize-1))==0){
            System.out.println("Optimized Server");
        } else {
            System.out.println("Standard Server");
        }
        sc.close();
    }
}
