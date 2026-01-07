
import java.util.*;
public class Array4 {
    public static void main(String args []){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the array size:");
        int arrsize=sc.nextInt();
        int arr[]=new int [arrsize];
        System.out.print("Enter the array elements:");
        for(int i=0;i<arrsize;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Duplicate elements are:");
        for(int i=0;i<arrsize;i++){
            int f=0;
            for(int j=i;j<arrsize;j++){
                if(arr[i]==arr[j]){
                    f++;
                }

            }
            if(f==1){
                System.out.print(arr[i]+" ");
            }
        }
    }
}
