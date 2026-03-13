// //Day 6->1
import java.util.*;
public class q7{
    public static void main (String[] args){
        Scanner sc=new Scanner (System.in);
        String item=sc.nextLine();

        int cost=0;

        switch (item.toLowerCase()) {
            case "pizza" :
            System.out.println("enter the size:");
            String size=sc.nextLine();
            if (size.equalsIgnoreCase("small")) {
                cost=150;
            }else if (size.equalsIgnoreCase("medium")){
                cost=250;
            }else if (size.equalsIgnoreCase("large")){
                cost=350;
            }else{
                System.out.println("invalid");
            }
            System.out.println(cost);
            break;

            case "burger":
            System.out.println("enter which one you want veg/non-veg:");
            String type=sc.nextLine();
            if (type.equalsIgnoreCase("veg")){
                cost=150;
            }else if (type.equalsIgnoreCase("non-veg")){
                cost=200;
            } else{
                System.out.println("Not available");  
            }
            System.out.println("cost");
            break;

            case "pasta":
            System.out.println("enter which one red sause or white sause");
            String flavour=sc.nextLine();
            if (flavour.equalsIgnoreCase("white sause")){
                cost=300;
            }else if (flavour.equalsIgnoreCase("red sause:")){
                cost=250;
            }else{
                System.out.println("not available...");
            }
            System.out.println(cost);
            break;
        }
    }
}     