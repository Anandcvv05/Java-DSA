// loops
// counter

// import java.util.*;
// public class loops{
//     public static void main (String [] args){
//         Scanner sc=new Scanner (System.in);
//         for(int i=0;i<=10;i++){
//             System.out.print(i +" ");
//         }
//     }
// }


// while
// import java.util.*;
// public class loops{
//     public static void main(String [] args){
//         Scanner sc=new Scanner (System.in);
//         int i=0;
//         while (i<=10){
//             System.out.println(i);
//             i=i+1;
//         }
//     }
// }


// // // // do while
// // // import java.util.*;
// // // public class loops{
// // //     public static void main(String [] args){
// // //         Scanner sc= new Scanner (System.in);
// // //         int i=0;
// // //         do {
// // //             System.out.println(i);
// // //             i=i+1;

// // //         } while (i<=10);
// // //     }
// // // }


// //  //question
// //  // add number with a given number
import java.util.*;
public class loops {
    public static void main(String [] args) {
         Scanner sc= new Scanner (System.in);
         int n =sc.nextInt();
         int sum =0;
         for(int i=0;i<=n;i++){
            sum=sum+i;

         }
         System.out.println(sum);
    }
}


// // table
// import java.util.*;
// public class loops {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         for (int i = 1; i < 11; i++) {
//             System.out.println(i * n);
//         }
//     }   
// }