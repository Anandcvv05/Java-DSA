import java.util.*;
public class q11 {
    public static void main (String [] args) {
        Scanner sc=new Scanner (System.in);

        System.out.println("Enter membership type(standard/premium:");
        String membership=sc.nextLine();

        System.out.println("Enter number of pending books :");
        int pendingbooks=sc.nextInt();

        System.out.println("enter the behaviour status score:");
        int behaviourscore=sc.nextInt();

        String Accessstatus="";

        if (membership.equalsIgnoreCase("premium") && pendingbooks==0 && behaviourscore >=90) {
            Accessstatus="Full Access";

        } else if (membership.equalsIgnoreCase("standard") && pendingbooks<=2 && behaviourscore>=70) {
            Accessstatus="Limited Access";

        } else if (pendingbooks>5) {
            Accessstatus="overrides everything or Blocked";

        } else if (behaviourscore< 50 ) {
            Accessstatus="Counsel Required";
        } else {
            Accessstatus="Pending";
        }
    }
}