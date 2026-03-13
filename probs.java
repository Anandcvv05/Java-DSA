// // // // // // // // // // // Day 1->1
// // // // // // // // // // import java.util.*;
// // // // // // // // // // public class probs{
// // // // // // // // // //     public static void main (String [] args){
// // // // // // // // // //         Scanner sc=new Scanner(System.in);
// // // // // // // // // //         int a= sc.nextInt();
// // // // // // // // // //         int b=sc.nextInt();
// // // // // // // // // //         int c=a+b;
// // // // // // // // // //         System.out.println(c);
// // // // // // // // // //     }
// // // // // // // // // // }



// // // // // // // // // //Day 2 ->1
// // // // // // // // // import java.util.*;
// // // // // // // // // public class probs{
// // // // // // // // //     public static void main(String[] args){
// // // // // // // // //         Scanner sc=new Scanner (System.in);
// // // // // // // // //         int a=sc.nextInt();
// // // // // // // // //         int b=sc.nextInt();
// // // // // // // // //         if (a>b) {
// // // // // // // // //             System.out.println("greater");

// // // // // // // // //         } else if (a<b) {
// // // // // // // // //             System.out.println("less");

// // // // // // // // //         } else {
// // // // // // // // //             System.out.println("equal");
// // // // // // // // //         }
// // // // // // // // //     }
// // // // // // // // // }


// // // // // // // // // Day 2 ->2
// // // // // // // // import java.util.*;
// // // // // // // // public class probs{
// // // // // // // //     public static void main (String [] args){
// // // // // // // //         Scanner sc=new Scanner(System.in);
// // // // // // // //         int age=sc.nextInt();
// // // // // // // //         if (age>=18) {
// // // // // // // //             System.out.println("eligeble to vote");

// // // // // // // //         } else {
// // // // // // // //             System.out.println("not eligeble to vote");
// // // // // // // //         }
// // // // // // // //     }
// // // // // // // // }


// // // // // // // // Day 3->1
// // // // // // // import java.util.*;
// // // // // // // public class probs{
// // // // // // //     public static void main(String [] args) {
// // // // // // //         Scanner sc=new Scanner(System.in);
// // // // // // //         int [] scores={45,78,12,89,34,67};

// // // // // // //         int max = scores[0];
// // // // // // //         int min = scores[0];

// // // // // // //         for (int i=1;i<scores.length;i++) {
// // // // // // //             if (scores [i]> max) {
// // // // // // //                 max=scores[i];
// // // // // // //             }
// // // // // // //             if (scores[i]<min) {
// // // // // // //                 min=scores[i];

// // // // // // //             }
// // // // // // //         }
// // // // // // //         System.out.println("Max:" +max);
// // // // // // //         System.out.println("Min:" +min);
// // // // // // //     }
// // // // // // // }


// // // // // // // Day 4->1
// // // // // // // import java.util.*;
// // // // // // // public class probs{
// // // // // // //     public static void main (String[]args){
// // // // // // //         Scanner sc=new Scanner (System.in);
// // // // // // //         int m=sc.nextInt();
// // // // // // //         int n=sc.nextInt();

// // // // // // //         if (m>n) {
// // // // // // //             System.out.println("1");

// // // // // // //         } else {
// // // // // // //             int product=1;
// // // // // // //             for (int i=m;i<=n;i++) {
// // // // // // //                 product*=i;

// // // // // // //             }
// // // // // // //             System.out.println(product);
// // // // // // //         }
// // // // // // //     }
// // // // // // // }


// // // // // // // Day 5->1
// // // // // import java.util.*;
// // // // // public class probs{
// // // // //     public static void main(String []args){
// // // // //         Scanner sc=new Scanner(System.in);

// // // // //         int m=sc.nextInt();
// // // // //         int n=sc.nextInt();

// // // // //         if (m>n) {
// // // // //             System.out.println("1");

// // // // //         } else {
// // // // //             int product=1;
// // // // //             for (int i=m;i<=n;i++){
// // // // //                 if(i% 2 !=0){
// // // // //                     product*=i;
// // // // //                 }
// // // // //             }
// // // // //             System.out.println(product);
// // // // //         }
// // // // //     }
// // // // // }


// // // // // // //Day 6->1
// // // // // import java.util.*;
// // // // // public class probs{
// // // // //     public static void main (String[] args){
// // // // //         Scanner sc=new Scanner (System.in);
// // // // //         String item=sc.nextLine();

// // // // //         int cost=0;

// // // // //         switch (item.toLowerCase()) {
// // // // //             case "pizza" :
// // // // //             System.out.println("enter the size:");
// // // // //             String size=sc.nextLine();
// // // // //             if (size.equalsIgnoreCase("small")) {
// // // // //                 cost=150;
// // // // //             }else if (size.equalsIgnoreCase("medium")){
// // // // //                 cost=250;
// // // // //             }else if (size.equalsIgnoreCase("large")){
// // // // //                 cost=350;
// // // // //             }else{
// // // // //                 System.out.println("invalid");
// // // // //             }
// // // // //             System.out.println(cost);
// // // // //             break;

// // // // //             case "burger":
// // // // //             System.out.println("enter which one you want veg/non-veg:");
// // // // //             String type=sc.nextLine();
// // // // //             if (type.equalsIgnoreCase("veg")){
// // // // //                 cost=150;
// // // // //             }else if (type.equalsIgnoreCase("non-veg")){
// // // // //                 cost=200;
// // // // //             } else{
// // // // //                 System.out.println("Not available");  
// // // // //             }
// // // // //             System.out.println("cost");
// // // // //             break;

// // // // //             case "pasta":
// // // // //             System.out.println("enter which one red sause or white sause");
// // // // //             String flavour=sc.nextLine();
// // // // //             if (flavour.equalsIgnoreCase("white sause")){
// // // // //                 cost=300;
// // // // //             }else if (flavour.equalsIgnoreCase("red sause:")){
// // // // //                 cost=250;
// // // // //             }else{
// // // // //                 System.out.println("not available...");
// // // // //             }
// // // // //             System.out.println(cost);
// // // // //             break;
// // // // //         }
// // // // //     }
// // // // // }       



// // // // // Day 7
// // // // import java.util.*;
// // // // public class probs {
// // // //     public static void main (String [] args) {
// // // //         Scanner sc= new Scanner (Ssytem.in);
// // // //         int m=sc.nextInt();
// // // //         int n=sc.nextInt();

// // // //         if (m>n) {
// // // //             System.out.println("0");

// // // //         } else {
// // // //             long sum =1;
// // // //             for (int i=m;i<=n;i++){
// // // //                 sum+=factorial(i);
// // // //             }
// // // //             System.out.println(sum);
// // // //         }
// // // //     }
// // // //     public static int factorial (int num) {
// // // //         int fact=1;
// // // //         for (int i=1;i<=num;i++) {
// // // //             fact*=i;
// // // //         }
// // // //         return fact;
// // // //     }
// // // // }


// // // //Day 8
// // // import java.util.*;
// // // public class probs {
// // //     public static void main (String [] args) {
// // //         Scanner sc=new Scanner (System.in);

// // //         System.out.println("Enter the Password:");
// // //         String password=sc.nextLine();
// // //         int strength=0;
// // //         if (password.length()>=8) {
// // //             strength++;
// // //         }

// // //         boolean hasUpper= false, hasLower=false, hasDigit=false,hasSpcial=false;

// // //         for (int i=0;i<=password.length();i++) {
// // //             char ch=password.charAt(i);
// // //         }if (ch>='A' && ch>='Z') {
// // //             hasUpper=true;
// // //         }else if (ch>='a' && ch>='z') {
// // //             hasLower=true;
// // //         }else if (ch>='0' && ch>='9') {
// // //             hasDigit=true;
// // //         }else {
// // //             hasSpecial=true;
// // //         }if (strength ==5){
// // //             System.out.println("Strong Password.");
// // //         }else if (strength==3) {
// // //             System.out.println("Moderate Password.");
// // //         }else {
// // //             System.out.println("Weak Password.");
// // //         }
// // //         break;
// // //    }
// // // }


// import java.util.*;
// public class probs{
//     public static void main (String [] args) {
//         Scanner sc=new Scanner (System.in) ;

//         int m=sc.nextInt();
//         int n=sc.nextInt();

//         if (m>n) {
//             System.out.println("invalid range");
//             System.out.println("1");
//             return;

//         } else if ( m==n) {
//             System.out.println(m);
//             return;
//         }
//         long product=1;
//         boolean foundodd=false;

//         for (int i=m;i<=n;i++) {
//             if (i%2!=0 && i%5!=0) {
//                 product*=i;
//                 foundodd=true;
//             } else if (i>100000) {
//                 System.out.println("invaild range");
//             }
//         }
//         if (! foundodd) {
//             System.out.println("0");
//         } else {
//             System.out.println(product);
//         }
//     }
// }