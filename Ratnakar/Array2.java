import java.util.*;
public class Array2 {
    public static void main(String args []){
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the array size:");
        int arrsize=sc.nextInt();
        System.out.print("enter the elements:");
        int arr[]=new int [arrsize]; 
        for(int i=0;i<arrsize;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arrsize;i++){
            System.out.println("the element at index"+ i+ 
            
            arr[i]);
        }
    }
}
