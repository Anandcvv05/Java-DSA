// // Class 5
// Q1
// import java.util.*;
// public class patterns {
//     public static void main(String [] args) {
//         Scanner sc =new Scanner (System.in);
//         int m=sc.nextInt();
//         int n=sc.nextInt();
//         for (int i=1;i<=m;i++){
//             for (int j=1;j<=n;j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
    
// }


// Q2
// import java.util.*;
// public class patterns {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         int m=sc.nextInt();
//         int n=sc.nextInt();
//         for (int i=1;i<=m;i++) {
//             for (int j=1;j<=n;j++) {
//                 if (i==1 || j==1 || i==m || j==n) {
//                     System.out.print("*");
//                 } else {
//                     System.out.print(" ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }


// Q3
// import java.util.*;
// public class patterns {
//     public static void main (String [] args) {
//         Scanner sc=new Scanner (System .in) ;
//          int m=sc.nextInt();
//          for (int i=1;i<=m;i++){
//             for (int j=1;j<=i;j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//          }
//     }
// }


// Q4
// import java.util.*;
// public class patterns {
//     public static void main(String [] args) {
//         Scanner sc=new Scanner (System.in);
//         int m=sc.nextInt();
//         for (int i=m;i>=1;i--) {
//             for (int j=1;j<=i;j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }


// Q5
// import java.util.*;
// public class patterns {
//     public static void main(String [] args) {
//         Scanner sc=new Scanner (System.in);
//         int m=sc.nextInt();
//         for (int i=1;i<=m;i++) {
//             for (int j=1;j<=m-i;j++) {
//                 System.out.print(" ");
//             }
//             for (int j=1;j<=i;j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }


// Q6
// import java.util.*;
// public class patterns {
//     public static void main(String [] args) {
//         Scanner sc=new Scanner (System.in);
//         int m=sc.nextInt();
//         for (int i=1;i<=m;i++) {
//             for (int j=1;j<=i;j++){
//                 System.out.print(j+" ");
//             }
//             System.out.println();
//         }
//     }    
// }


// Q7
// import java.util.*;
// public class patterns {
//     public static void main(String [] args) {
//         Scanner sc=new Scanner(System.in) ;
//         int m=sc.nextInt();
//         for (int i=1;i<=m;i++){
//             for (int j=1;j<m-i+1;j++){
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//     }
// }


// Q8
// import java.util.*;
// public class patterns {
//     public static void main(String [] args) {
//         Scanner sc=new Scanner(System.in);
//         int m=sc.nextInt();
//         int number=1;
//         for (int i=1;i<=m;i++) {
//             for (int j=1;j<=i;j++) {
//                 System.out.print(number+" ");
//                 number++;
//             }
//             System.out.println();
//         }
//     }
// }


// Q9
// import java.util.*;
// public class patterns {
//     public static void main (String [] args) {
//     Scanner sc=new Scanner (System.in) ;
//     System.out.println("Enter the number:");
//     int m=sc.nextInt();

//     boolean isPrime=true;

//     if (m<=1) {
//         isPrime=false;
//     } else {
//         for (int i=2;i<=m/2;i++) {
//             if (m%i==0) {
//                 isPrime=false;
//                 break;
//             }
//         }
//     }
//     if (isPrime) {
//         System.out.println(m+"is a prime");
//     }else{
//         System.out.println(m+"not prime");
//     }

//     } 
// }



// Q10
