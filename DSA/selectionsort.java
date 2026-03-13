import java.util.*;
public class selectionsort {
    public static void main (String [] args) {
        Scanner sc=new Scanner (System.in);
        int [] arr={10,20,30,50,40};
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int min=i;
            for (int j=i+1;j<n;j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            int temp=arr[min];
            arr [min]=arr[i];
            arr[i]=temp;
        }
        System.out.println("Sorted arr:"+Arrays.toString(arr));
    }
}