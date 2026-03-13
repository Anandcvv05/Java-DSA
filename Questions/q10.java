import java.util.*;
public class q10 {
    public static void main (String [] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("1 -> Train Timings");
        System.out.println("2 -> Train Fare Details");
        System.out.println("3 -> Seat Availability");
        System.out.println("4 -> Platform Number");
        System.out.println("5 -> Exit");

        int choice=sc.nextInt();

        switch (choice) {
            case 1 :
            System.out.println("Train Timings: Train departs at 10:30 AM and arrives at 5:00 PM.");
            break;

            case 2:
            System.out.println("Train Fare Details: Sleeper - ₹450, AC - ₹1200.");
            break;

            case 3:
            System.out.println("Seat Availability: 25 seats available in Sleeper class.");
            break;

            case 4:
            System.out.println("Platform Number: Train will arrive at Platform No. 3.");
            break;

            case 5:
            System.out.println("Thank you! Have a safe journey.");
            break;

            default:
            System.out.println("please select the options between 1 to 5");
        }
        sc.close();
    }
}