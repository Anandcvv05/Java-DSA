import java.util.*;
public class q13 {
    public static void main (String [] args) {
        Scanner sc= new Scanner(System.in) ;

        System.out.println("Enter Worker Type Permanent/Contract/Intern:");
        String workertype =sc.nextLine();

        System.out.println("Enter How Many Years Of Experience:");
        int experience=sc.nextInt();

        System.out.println("Performance Score:");
        int performancescore=sc.nextInt();

        System.out.println("How Many Number Of Projects Completed:");
        int projects=sc.nextInt();

        double salary =0;
        double bonus=0;
        double allowence=0;

        if (workertype.equalsIgnoreCase("permanent")) {
        } else if (experience>10){
            salary=10000;
        } else if(experience >=5) {
            salary=70000;
        } else if (experience<5) {
            salary=50000;
        }else if (projects>5){
            allowence=5000;
        }else if (workertype.equalsIgnoreCase("Contractor")){
        }else if (experience>5){
            salary=60000;
        }else if (experience<5) {
            salary=40000;
        }else if (projects>3) {
            allowence=3000;
        } else {
            System.out.println("Invalid Worker");
            return;
        }
        if (performancescore>=90) {
            bonus=0.2*salary;
        }else if (performancescore>=75){
            bonus=0.1*salary;
        }else if (performancescore<75){
            bonus=0;

            double totalsalary=bonus+allowence+salary;

            System.out.println("salary"+(int)salary);
            System.out.println("allowence"+(int)allowence);
            System.out.println("bonus"+(int)bonus);
            System.out.println("total salary"+(int)totalsalary);
        }
    }
}