import java.util.*;
public class q14 {
    public static void main (String [] args) {
        Scanner sc=new Scanner (System.in);

        System.out.println("Enter the flavour v/c/s/m:");
        String flavours=sc.nextLine();

        System.out.println("Enter price:");
        Double price=sc.nextDouble();

        double discount=0;

        if (flavours.equalsIgnoreCase("v")) {
            discount=0.10;
        } else if (flavours.equalsIgnoreCase("c")) {
            discount=0.15;
        }else if (flavours.equalsIgnoreCase("s")) {
            discount=0.20;
        }else if (flavours.equalsIgnoreCase("m")) {
            discount=0.05;
        } else {
            discount=0.0;
        }
        double finalprice=price-(price*discount);
        System.out.println("final price="+(int)finalprice);
    }
}