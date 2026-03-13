import java.util.*;
public class linearsearch {
    public static void main (String [] args) {
        Scanner sc=new Scanner(System.in);
        int [] arr={10,20,30,40,40,50};
        int target=20;
        int index=-1;
        for (int i=0;i<arr.length;i++){
            if (arr[i]==target){
                index=i;
                break;
            }
        }if (index !=-1){
            System.out.println("element found at index :"+index);
        } else{
            System.out.println("element not found");
        }
    }
}