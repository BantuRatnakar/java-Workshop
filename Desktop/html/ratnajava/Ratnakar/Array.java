import java.util.*;
public class Array {
    public static void main(String args []){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the array");
        int arrsize=sc.nextInt();
        int arr[]=new int [arrsize];
        System.out.print("enter the elements:");
        for(int i=0;i<arrsize;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("the array is:"+Arrays.toString(arr));
    }
}    
    

