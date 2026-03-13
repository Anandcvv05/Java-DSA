import java.util.*;
public class bubblesort{
    public static void main (String [] args){
        Scanner sc=new Scanner (System.in);
        int [] arr={2345,1,22222,3,2};
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if (arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println("Sported arr:"+Arrays.toString(arr));
    }
}