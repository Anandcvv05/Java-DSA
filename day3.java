import java.util.*;
public class day3 {
    public static void main (String [] args){
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();

        int count0 =0, count1=0, count2=0;
        for(int i=0;i<n;i++){
            int value=sc.nextInt();

            if (value==0){
                count0++;
            } else if (value==1){
                count1++;
            }else if (value==2){
                count2++;
            }
        }
        for (int i=0;i<count0;i++){
            System.out.println("0");
        }
        for (int i=0;i<count1;i++){
            System.out.println("1");
        }
        for (int i=0;i<count2;i++){
            System.out.println("2");
        }
        sc.close();
    }
}
